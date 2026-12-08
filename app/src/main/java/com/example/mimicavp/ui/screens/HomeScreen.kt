package com.example.mimicavp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(onPlayClick: () -> Unit) {
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(Modifier.fillMaxSize().padding(horizontal = 28.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(shape = RoundedCornerShape(32.dp), color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(124.dp)) {
                Box(contentAlignment = Alignment.Center) { Text("🎭", fontSize = 66.sp) }
            }
            Spacer(Modifier.height(28.dp))
            Text("MÍMICA VP", style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Black, letterSpacing = 1.5.sp, color = MaterialTheme.colorScheme.primary),
                textAlign = TextAlign.Center)
            Spacer(Modifier.height(10.dp))
            Text("¡Actúa, adivina y gana!", style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
            Spacer(Modifier.height(36.dp))
            Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
                Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("PARTIDA PARA 2 O MÁS", style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary)
                    Spacer(Modifier.height(8.dp))
                    Text("Rondas contrarreloj\nPalabras sorpresa\nRanking final",
                        textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyLarge)
                }
            }
            Spacer(Modifier.height(36.dp))
            Button(onClick = onPlayClick, modifier = Modifier.fillMaxWidth().height(64.dp),
                shape = RoundedCornerShape(22.dp)) {
                Icon(Icons.Default.PlayArrow, null, modifier = Modifier.size(28.dp))
                Spacer(Modifier.width(8.dp))
                Text("¡JUGAR!", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold))
            }
        }
    }
}