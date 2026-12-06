package com.practicas.sara.gamegym.domain.repository


import com.practicas.sara.gamegym.domain.model.GameState


interface GameRepository {
    fun getGameState(): GameState
    fun saveGameState(gameState: GameState)
}