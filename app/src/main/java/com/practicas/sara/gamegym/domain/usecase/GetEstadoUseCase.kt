package com.practicas.sara.gamegym.domain.usecase

import com.practicas.sara.gamegym.domain.model.GameState
import com.practicas.sara.gamegym.domain.repository.GameRepository

class GetEstadoUseCase(private val repository: GameRepository) {
    fun ejecutar(): GameState {
        return repository.getGameState()
    }
}