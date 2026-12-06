package com.practicas.sara.gamegym.domain.model


data class GameState(
    val player: Player = Player(),
    val dia: Int = 1,
    val ejercicioHoy: Boolean = false,
    val gameOver: Boolean = false
)