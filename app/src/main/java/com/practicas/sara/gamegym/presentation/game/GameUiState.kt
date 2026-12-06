package com.practicas.sara.gamegym.presentation.game

import com.practicas.sara.gamegym.domain.model.GameState

data class GameUiState(
    val gameState: GameState = GameState(),
    val mensajeError: String? = null // Aquí guardaremos "Sin energía", "Lleno", etc.
)