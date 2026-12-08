package com.example.mimicavp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mimicavp.model.GameUiState
import com.example.mimicavp.ui.components.ActionButtons
import com.example.mimicavp.ui.components.TimerDisplay
import com.example.mimicavp.ui.components.WordCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(uiState: GameUiState, totalPlayers: Int, onGotIt: () -> Unit, onSkip: () -> Unit,
    onStart: () -> Unit, onNextPlayer: () -> Unit, onFinish: () -> Unit) {
    if (uiState.isRoundOver) {
        SummaryScreen(uiState.currentPlayerName, uiState.score, uiState.skipped,
            uiState.currentPlayerIndex >= totalPlayers - 1, onNextPlayer, onFinish)
        return
    }
    if (uiState.isGameOver) { onFinish(); return }

    Scaffold(topBar = {
        TopAppBar(title = { Column {
            Text(uiState.currentPlayerName, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            Text("Jugador ${uiState.currentPlayerIndex + 1}/$totalPlayers · Aciertos ${uiState.score} · Pases ${uiState.skipped}",
                style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        } }, actions = { TimerDisplay(uiState.timeLeftSeconds, Modifier.padding(end = 8.dp)) })
    }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                if (!uiState.isRunning) {
                    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                        Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Text("¡Tu turno!", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black))
                            Text(uiState.currentPlayerName, style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary)
                            Text("Pasa el teléfono al jugador que actúa.", textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                style = MaterialTheme.typography.bodyMedium)
                            Button(onClick = onStart, Modifier.fillMaxWidth().height(56.dp), shape = MaterialTheme.shapes.large) {
                                Text("EMPEZAR RONDA", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                            }
                        }
                    }
                } else WordCard(uiState.currentWord)
            }
            ActionButtons(onGotIt, onSkip, uiState.isRunning)
        }
    }
}