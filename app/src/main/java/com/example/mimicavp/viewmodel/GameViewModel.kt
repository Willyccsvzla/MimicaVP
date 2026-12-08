package com.example.mimicavp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mimicavp.data.WordsData
import com.example.mimicavp.model.GameConfig
import com.example.mimicavp.model.GameUiState
import com.example.mimicavp.model.PlayerResult
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    // Configuración actual de la partida
    private var config: GameConfig = GameConfig()

    // Lista de palabras barajada una vez al inicio (sin repetir entre jugadores)
    private var wordPool: MutableList<String> = mutableListOf()
    private var wordIndex: Int = 0

    // Resultados acumulados por jugador
    private val results: MutableList<PlayerResult> = mutableListOf()

    // Job del temporizador (cancelable)
    private var timerJob: Job? = null

    // ─── Inicialización de partida ─────────────────────────────────────────────

    /**
     * Llama esto desde ConfigScreen antes de navegar al juego.
     * Baraja las palabras una única vez para toda la partida.
     */
    fun startGame(gameConfig: GameConfig) {
        config = gameConfig
        results.clear()
        wordIndex = 0

        // Mezclar palabras de categorías seleccionadas una sola vez
        wordPool = WordsData.getShuffledWords(config.selectedCategories).toMutableList()

        _uiState.update {
            GameUiState(
                currentWord = nextWord(),
                currentPlayerName = config.playerNames.firstOrNull() ?: "Jugador 1",
                currentPlayerIndex = 0,
                timeLeftSeconds = config.roundTimeSeconds,
                score = 0,
                skipped = 0,
                isRunning = false,
                isRoundOver = false,
                isGameOver = false,
                results = emptyList()
            )
        }
    }

    // ─── Control del temporizador ──────────────────────────────────────────────

    /** Arranca el countdown del jugador actual */
    fun startTimer() {
        if (_uiState.value.isRunning) return
        _uiState.update { it.copy(isRunning = true) }

        timerJob = viewModelScope.launch {
            while (_uiState.value.timeLeftSeconds > 0 && _uiState.value.isRunning) {
                delay(1_000)
                _uiState.update { it.copy(timeLeftSeconds = it.timeLeftSeconds - 1) }
            }
            // Tiempo agotado → terminar ronda
            if (_uiState.value.timeLeftSeconds <= 0) {
                endRound()
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
        _uiState.update { it.copy(isRunning = false) }
    }

    // ─── Acciones del jugador ──────────────────────────────────────────────────

    /** El jugador adivinó correctamente */
    fun onGotIt() {
        if (!_uiState.value.isRunning) return
        _uiState.update { it.copy(score = it.score + 1, currentWord = nextWord()) }
    }

    /** El jugador pasa a la siguiente palabra */
    fun onSkip() {
        if (!_uiState.value.isRunning) return
        _uiState.update { it.copy(skipped = it.skipped + 1, currentWord = nextWord()) }
    }

    // ─── Fin de ronda y transición ─────────────────────────────────────────────

    /** Se llama cuando el tiempo llega a 0 */
    private fun endRound() {
        stopTimer()
        val state = _uiState.value

        // Guardar resultado del jugador actual
        results.add(
            PlayerResult(
                playerName = state.currentPlayerName,
                score = state.score,
                skipped = state.skipped
            )
        )

        _uiState.update {
            it.copy(
                isRunning = false,
                isRoundOver = true,
                results = results.toList()
            )
        }
    }

    /** Avanza al siguiente jugador o termina la partida */
    fun nextPlayer() {
        val nextIndex = _uiState.value.currentPlayerIndex + 1

        if (nextIndex >= config.playerNames.size) {
            // Todos jugaron → ranking final
            _uiState.update { it.copy(isRoundOver = false, isGameOver = true) }
        } else {
            val nextName = config.playerNames[nextIndex]
            _uiState.update {
                GameUiState(
                    currentWord = nextWord(),
                    currentPlayerName = nextName,
                    currentPlayerIndex = nextIndex,
                    timeLeftSeconds = config.roundTimeSeconds,
                    score = 0,
                    skipped = 0,
                    isRunning = false,
                    isRoundOver = false,
                    isGameOver = false,
                    results = results.toList()
                )
            }
        }
    }

    // ─── Helpers ───────────────────────────────────────────────────────────────

    /** Devuelve la siguiente palabra del pool (cíclico si se acaban) */
    private fun nextWord(): String {
        if (wordPool.isEmpty()) return "Sin palabras"
        if (wordIndex >= wordPool.size) wordIndex = 0
        return wordPool[wordIndex++]
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
