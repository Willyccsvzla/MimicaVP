package com.example.mimicavp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mimicavp.model.PlayerResult

@Composable
fun RankingScreen(
    results:    List<PlayerResult>,
    onPlayAgain: () -> Unit,
    onHome:      () -> Unit
) {
    // Ordenar de mayor a menor aciertos
    val sorted = results.sortedByDescending { it.score }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier            = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🏆 Ranking Final", fontSize = 36.sp, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center)

            Spacer(Modifier.height(24.dp))

            LazyColumn(
                modifier            = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(sorted) { index, result ->
                    val medal = when (index) {
                        0 -> "🥇"
                        1 -> "🥈"
                        2 -> "🥉"
                        else -> "${index + 1}."
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors   = if (index == 0)
                            CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                        else
                            CardDefaults.cardColors()
                    ) {
                        Row(
                            modifier              = Modifier.padding(16.dp).fillMaxWidth(),
                            verticalAlignment     = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text  = "$medal  ${result.playerName}",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                            )
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    "${result.score} aciertos",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color      = MaterialTheme.colorScheme.primary
                                    )
                                )
                                Text(
                                    "${result.skipped} pases",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            Button(
                onClick  = onPlayAgain,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape    = MaterialTheme.shapes.extraLarge
            ) {
                Text(
                    "Jugar de nuevo",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }

            Spacer(Modifier.height(12.dp))

            OutlinedButton(
                onClick  = onHome,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape    = MaterialTheme.shapes.extraLarge
            ) {
                Text("Inicio")
            }
        }
    }
}
