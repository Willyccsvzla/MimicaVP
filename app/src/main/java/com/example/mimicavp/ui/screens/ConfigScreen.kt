package com.example.mimicavp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mimicavp.data.WordsData
import com.example.mimicavp.model.GameConfig

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ConfigScreen(
    initialConfig: GameConfig = GameConfig(),
    onStartGame: (GameConfig) -> Unit
) {
    // ── Estado local ──────────────────────────────────────────────────────────
    var playerCount by remember { mutableIntStateOf(initialConfig.playerNames.size.coerceIn(2, 6)) }
    var playerNames by remember {
        mutableStateOf(
            List(playerCount) { i -> initialConfig.playerNames.getOrElse(i) { "Jugador ${i + 1}" } }
        )
    }
    var roundTime by remember { mutableIntStateOf(initialConfig.roundTimeSeconds) }
    var selectedCategories by remember { mutableStateOf(initialConfig.selectedCategories.toMutableSet()) }

    val timeOptions = listOf(60, 90, 120)
    val allCategories = WordsData.categories.map { it.name }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Configuración de partida") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Spacer(Modifier.height(4.dp))

            // ── Número de jugadores ───────────────────────────────────────────
            Text("Jugadores", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                IconButton(
                    onClick = {
                        if (playerCount > 2) {
                            playerCount--
                            playerNames = playerNames.take(playerCount)
                        }
                    }
                ) { Icon(Icons.Default.Remove, "Quitar jugador") }

                Text(
                    text  = "$playerCount",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                )

                IconButton(
                    onClick = {
                        if (playerCount < 6) {
                            playerCount++
                            playerNames = playerNames + "Jugador $playerCount"
                        }
                    }
                ) { Icon(Icons.Default.Add, "Agregar jugador") }
            }

            // Campos de nombre por jugador
            playerNames.forEachIndexed { i, name ->
                OutlinedTextField(
                    value         = name,
                    onValueChange = { newName ->
                        playerNames = playerNames.toMutableList().also { it[i] = newName }
                    },
                    label    = { Text("Nombre del jugador ${i + 1}") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Divider()

            // ── Tiempo por ronda ──────────────────────────────────────────────
            Text("Tiempo por ronda", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                timeOptions.forEach { t ->
                    FilterChip(
                        selected = roundTime == t,
                        onClick  = { roundTime = t },
                        label    = { Text("${t}s") }
                    )
                }
            }

            Divider()

            // ── Categorías ────────────────────────────────────────────────────
            Text("Categorías", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                allCategories.forEach { cat ->
                    val checked = cat in selectedCategories
                    FilterChip(
                        selected = checked,
                        onClick  = {
                            selectedCategories = selectedCategories.toMutableSet().apply {
                                if (checked) remove(cat) else add(cat)
                            }
                        },
                        label = { Text(cat) }
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            // ── Botón iniciar ─────────────────────────────────────────────────
            Button(
                onClick = {
                    if (selectedCategories.isNotEmpty()) {
                        val config = GameConfig(
                            playerNames        = playerNames,
                            roundTimeSeconds   = roundTime,
                            selectedCategories = selectedCategories.toSet()
                        )
                        onStartGame(config)
                    }
                },
                enabled  = selectedCategories.isNotEmpty(),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape    = MaterialTheme.shapes.extraLarge
            ) {
                Text(
                    "Comenzar partida",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}
