package com.example.mimicavp.model

// Configuración de la partida
data class GameConfig(
    val playerNames: List<String> = listOf("Jugador 1", "Jugador 2"),
    val roundTimeSeconds: Int = 60,
    val selectedCategories: Set<String> = setOf("Venezuela", "Perú")
)

// Resultado de un jugador al terminar su ronda
data class PlayerResult(
    val playerName: String,
    val score: Int,       // aciertos
    val skipped: Int      // pases
)

// Estado de UI de la pantalla de juego
data class GameUiState(
    val currentWord: String = "",
    val currentPlayerName: String = "",
    val currentPlayerIndex: Int = 0,
    val timeLeftSeconds: Int = 60,
    val score: Int = 0,
    val skipped: Int = 0,
    val isRunning: Boolean = false,
    val isRoundOver: Boolean = false,
    val isGameOver: Boolean = false,
    val results: List<PlayerResult> = emptyList()
)
