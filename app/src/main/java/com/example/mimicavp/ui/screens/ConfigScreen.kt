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
fun ConfigScreen(initialConfig: GameConfig = GameConfig(), onStartGame: (GameConfig) -> Unit) {
    var playerCount by remember { mutableIntStateOf(initialConfig.playerNames.size.coerceIn(2, 6)) }
    var playerNames by remember {
        mutableStateOf(List(playerCount) { i -> initialConfig.playerNames.getOrElse(i) { "Jugador ${i + 1}" } })
    }
    var roundTime by remember { mutableIntStateOf(initialConfig.roundTimeSeconds.coerceIn(60, 120)) }
    val allCategories = WordsData.categories.map { it.name }
    var selectedCategories by remember {
        mutableStateOf(initialConfig.selectedCategories.intersect(allCategories.toSet()).ifEmpty {
            setOf("Venezuela", "Películas", "Música")
        }.toMutableSet())
    }
    val namesAreValid = playerNames.all { it.trim().isNotEmpty() } &&
        playerNames.map { it.trim().lowercase() }.distinct().size == playerNames.size

    Scaffold(topBar = { TopAppBar(title = { Text("Preparar partida") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp)
            .verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Spacer(Modifier.height(4.dp))
            Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                Column(Modifier.padding(18.dp)) {
                    Text("Jugadores", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    Text("Mínimo 2 personas · Pasen el mismo teléfono por turnos.",
                        style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        IconButton(onClick = { if (playerCount > 2) {
                            playerCount--; playerNames = playerNames.take(playerCount)
                        } }, enabled = playerCount > 2) { Icon(Icons.Default.Remove, "Quitar jugador") }
                        Text("$playerCount", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black))
                        IconButton(onClick = { if (playerCount < 6) {
                            playerCount++; playerNames = playerNames + "Jugador $playerCount"
                        } }, enabled = playerCount < 6) { Icon(Icons.Default.Add, "Agregar jugador") }
                    }
                }
            }
            playerNames.forEachIndexed { i, name ->
                OutlinedTextField(value = name, onValueChange = { value ->
                    playerNames = playerNames.toMutableList().also { it[i] = value }
                }, label = { Text("Nombre del jugador ${i + 1}") }, singleLine = true,
                    modifier = Modifier.fillMaxWidth(), isError = name.trim().isEmpty())
            }
            if (!namesAreValid) Text("Usa nombres distintos y no dejes campos vacíos.",
                color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)

            HorizontalDivider()
            Text("Tiempo por turno", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(60, 90, 120).forEach { seconds ->
                    FilterChip(selected = roundTime == seconds, onClick = { roundTime = seconds },
                        label = { Text("$seconds s") })
                }
            }
            HorizontalDivider()
            Text("Categorías", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                allCategories.forEach { category ->
                    val checked = category in selectedCategories
                    FilterChip(selected = checked, onClick = {
                        selectedCategories = selectedCategories.toMutableSet().apply {
                            if (checked) remove(category) else add(category)
                        }
                    }, label = { Text(category) })
                }
            }
            Button(onClick = {
                if (namesAreValid && selectedCategories.isNotEmpty()) onStartGame(GameConfig(
                    playerNames = playerNames.map { it.trim() }, roundTimeSeconds = roundTime,
                    selectedCategories = selectedCategories.toSet()))
            }, enabled = namesAreValid && selectedCategories.isNotEmpty(),
                modifier = Modifier.fillMaxWidth().height(58.dp), shape = MaterialTheme.shapes.large) {
                Text("Comenzar partida", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}
