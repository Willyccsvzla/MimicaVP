package com.example.mimicavp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mimicavp.model.GameConfig
import com.example.mimicavp.ui.screens.*
import com.example.mimicavp.ui.theme.MimicaVPTheme
import com.example.mimicavp.viewmodel.GameViewModel

// Rutas de navegación
object Routes {
    const val HOME    = "home"
    const val CONFIG  = "config"
    const val GAME    = "game"
    const val RANKING = "ranking"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MimicaVPTheme {
                MimicaVPApp()
            }
        }
    }
}

@Composable
fun MimicaVPApp() {
    val navController = rememberNavController()
    val viewModel: GameViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    // Configuración temporal mientras se navega a game
    var pendingConfig by remember { mutableStateOf<GameConfig?>(null) }

    NavHost(navController = navController, startDestination = Routes.HOME) {

        // ── Inicio ────────────────────────────────────────────────────────────
        composable(Routes.HOME) {
            HomeScreen(
                onPlayClick = { navController.navigate(Routes.CONFIG) }
            )
        }

        // ── Configuración ─────────────────────────────────────────────────────
        composable(Routes.CONFIG) {
            ConfigScreen(
                onStartGame = { config ->
                    pendingConfig = config
                    viewModel.startGame(config)
                    navController.navigate(Routes.GAME) {
                        popUpTo(Routes.HOME) // limpiar back stack hasta home
                    }
                }
            )
        }

        // ── Juego ─────────────────────────────────────────────────────────────
        composable(Routes.GAME) {
            GameScreen(
                uiState     = uiState,
                onGotIt     = viewModel::onGotIt,
                onSkip      = viewModel::onSkip,
                onStart     = viewModel::startTimer,
                onNextPlayer = {
                    // Si es el último jugador → ranking, si no → siguiente ronda
                    val config = pendingConfig
                    if (config != null &&
                        uiState.results.size >= config.playerNames.size) {
                        navController.navigate(Routes.RANKING) {
                            popUpTo(Routes.HOME)
                        }
                    } else {
                        viewModel.nextPlayer()
                    }
                },
                onFinish = {
                    navController.navigate(Routes.RANKING) {
                        popUpTo(Routes.HOME)
                    }
                }
            )
        }

        // ── Ranking Final ─────────────────────────────────────────────────────
        composable(Routes.RANKING) {
            RankingScreen(
                results     = uiState.results,
                onPlayAgain = {
                    // Volver a config para nueva partida
                    navController.navigate(Routes.CONFIG) {
                        popUpTo(Routes.HOME)
                    }
                },
                onHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }
    }
}
