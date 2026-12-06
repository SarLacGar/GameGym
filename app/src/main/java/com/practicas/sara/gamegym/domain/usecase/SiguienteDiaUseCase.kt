package com.practicas.sara.gamegym.domain.usecase

import com.practicas.sara.gamegym.domain.model.MotivoRechazo
import com.practicas.sara.gamegym.domain.model.Resultado
import com.practicas.sara.gamegym.domain.repository.GameRepository

class SiguienteDiaUseCase(private val repository: GameRepository) {

    fun ejecutar(): Resultado {
        val estado = repository.getGameState()

        if (estado.gameOver) {
            return Resultado(ok = false, motivo = MotivoRechazo.GAME_OVER)
        }

        // Si no hizo ejercicio, engorda
        val engorda = if (!estado.ejercicioHoy) 1 else 0
        val caloriasExtra = if (!estado.ejercicioHoy) 100 else 0

        val nuevoPeso = estado.player.peso + engorda
        val nuevasCalorias = estado.player.calorias + caloriasExtra

        // Límite de peso para perder el juego (por ejemplo, 100 kg)
        val finDelJuego = nuevoPeso >= 100

        val nuevoPlayer = estado.player.copy(
            peso = nuevoPeso,
            calorias = nuevasCalorias,
            energia = 100 // Recupera energía al dormir
        )

        val nuevoEstado = estado.copy(
            player = nuevoPlayer,
            dia = estado.dia + 1,
            ejercicioHoy = false, // Reset para el nuevo día
            gameOver = finDelJuego
        )

        repository.saveGameState(nuevoEstado)

        // Si el juego termina, podríamos devolver un motivo específico,
        // pero el ViewModel se dará cuenta al ver gameOver = true.
        return Resultado(ok = true)
    }
}