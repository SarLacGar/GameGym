package com.practicas.sara.gamegym.domain.usecase

import com.practicas.sara.gamegym.domain.model.MotivoRechazo
import com.practicas.sara.gamegym.domain.model.Resultado
import com.practicas.sara.gamegym.domain.repository.GameRepository

class ComerUseCase(private val repository: GameRepository) {

    // Límite de calorías para considerarse "lleno"
    private val limiteCalorias = 2000

    fun puedeComer(): Boolean {
        val estado = repository.getGameState()
        return estado.player.calorias < limiteCalorias && !estado.gameOver
    }

    fun ejecutar(): Resultado {
        val estado = repository.getGameState()

        if (estado.gameOver) {
            return Resultado(ok = false, motivo = MotivoRechazo.GAME_OVER)
        }
        if (estado.player.calorias >= limiteCalorias) {
            return Resultado(ok = false, motivo = MotivoRechazo.LLENO)
        }

        // Comer sube calorías y un poco de energía
        val nuevoPlayer = estado.player.copy(
            calorias = estado.player.calorias + 300,
            energia = minOf(estado.player.energia + 30, 100) // La energía no pasa de 100
        )

        val nuevoEstado = estado.copy(player = nuevoPlayer)
        repository.saveGameState(nuevoEstado)

        return Resultado(ok = true)
    }
}