package com.example.mimicavp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mimicavp.model.GameUiState
import com.example.mimicavp.ui.components.ActionButtons
import com.example.mimicavp.ui.components.TimerDisplay
import com.example.mimicavp.ui.components.WordCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    uiState: GameUiState,
    onGotIt: () -> Unit,
    onSkip:  () -> Unit,
    onStart: () -> Unit,         // arranca el temporizador
    onNextPlayer: () -> Unit,    // desde SummaryScreen
    onFinish: () -> Unit         // ir al ranking
) {
    // Cuando la ronda termina mostramos el resumen
    if (uiState.isRoundOver) {
        SummaryScreen(
            playerName  = uiState.currentPlayerName,
            score       = uiState.score,
            skipped     = uiState.skipped,
            isLastPlayer = uiState.results.size >= uiState.results.size, // se evalúa en nav
            onNextPlayer = onNextPlayer,
            onFinish     = onFinish
        )
        return
    }

    if (uiState.isGameOver) {
        onFinish()
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            uiState.currentPlayerName,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            "Aciertos: ${uiState.score}  |  Pases: ${uiState.skipped}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                },
                actions = {
                    TimerDisplay(
                        seconds  = uiState.timeLeftSeconds,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(bottom = 24.dp),
            verticalArrangement   = Arrangement.SpaceBetween,
            horizontalAlignment   = Alignment.CenterHorizontally
        ) {
            // Palabra central ocupa ~45% de la pantalla
            Box(
                contentAlignment = Alignment.Center,
                modifier         = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                if (!uiState.isRunning) {
                    // Pantalla de cuenta atrás antes de empezar
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "¿Listos?",
                            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold)
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(
                            uiState.currentPlayerName,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(32.dp))
                        Button(
                            onClick  = onStart,
                            modifier = Modifier.fillMaxWidth(0.6f).height(56.dp),
                            shape    = MaterialTheme.shapes.extraLarge
                        ) {
                            Text("¡Iniciar!", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        }
                    }
                } else {
                    WordCard(word = uiState.currentWord)
                }
            }

            // Botones Pase / Acierto
            ActionButtons(
                onGotIt = onGotIt,
                onSkip  = onSkip,
                enabled = uiState.isRunning
            )
        }
    }
}
