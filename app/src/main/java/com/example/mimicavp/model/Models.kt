package com.example.mimicavp.model

data class GameConfig(
    val playerNames: List<String> = listOf("Jugador 1", "Jugador 2"),
    val roundTimeSeconds: Int = 60,
    val selectedCategories: Set<String> = setOf("Venezuela", "Películas", "Música")
)
data class PlayerResult(val playerName: String, val score: Int, val skipped: Int)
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