package com.example.mimicavp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mimicavp.data.CategoryRepository
import com.example.mimicavp.model.GameConfig
import com.example.mimicavp.ui.screens.*
import com.example.mimicavp.ui.theme.MimicaVPTheme
import com.example.mimicavp.viewmodel.GameViewModel
import kotlinx.coroutines.launch

object Routes { const val HOME = "home"; const val CONFIG = "config"; const val GAME = "game"; const val RANKING = "ranking" }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        enableEdgeToEdge()
        setContent { MimicaVPTheme { MimicaVPApp() } }
    }
}

@Composable
fun MimicaVPApp() {
    val navController = rememberNavController()
    val viewModel: GameViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val repository = remember(context) { CategoryRepository(context) }
    val scope = rememberCoroutineScope()
    val savedConfig by repository.savedConfig.collectAsState(
        initial = Triple(60, setOf("Venezuela", "Películas", "Música"), 2)
    )
    val initialConfig = remember(savedConfig) {
        GameConfig(
            playerNames = List(savedConfig.third) { "Jugador ${it + 1}" },
            roundTimeSeconds = savedConfig.first,
            selectedCategories = savedConfig.second
        )
    }
    var pendingConfig by remember { mutableStateOf<GameConfig?>(null) }

    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) { HomeScreen(onPlayClick = { navController.navigate(Routes.CONFIG) }) }
        composable(Routes.CONFIG) {
            ConfigScreen(initialConfig = initialConfig, onStartGame = { config ->
                pendingConfig = config
                scope.launch { repository.saveConfig(config.roundTimeSeconds, config.selectedCategories, config.playerNames.size) }
                viewModel.startGame(config)
                navController.navigate(Routes.GAME) { popUpTo(Routes.HOME) }
            })
        }
        composable(Routes.GAME) {
            GameScreen(uiState = uiState, totalPlayers = pendingConfig?.playerNames?.size ?: 2,
                onGotIt = viewModel::onGotIt, onSkip = viewModel::onSkip, onStart = viewModel::startTimer,
                onNextPlayer = viewModel::nextPlayer, onFinish = {
                    navController.navigate(Routes.RANKING) { popUpTo(Routes.HOME) }
                })
        }
        composable(Routes.RANKING) {
            RankingScreen(results = uiState.results, onPlayAgain = {
                navController.navigate(Routes.CONFIG) { popUpTo(Routes.HOME) }
            }, onHome = {
                navController.navigate(Routes.HOME) { popUpTo(Routes.HOME) { inclusive = true } }
            })
        }
    }
}
