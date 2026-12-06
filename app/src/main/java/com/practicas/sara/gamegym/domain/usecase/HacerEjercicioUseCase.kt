package com.practicas.sara.gamegym.domain.usecase

import com.practicas.sara.gamegym.domain.model.MotivoRechazo
import com.practicas.sara.gamegym.domain.model.Resultado
import com.practicas.sara.gamegym.domain.repository.GameRepository

class HacerEjercicioUseCase(private val repository: GameRepository) {

    // Para saber si habilitar el botón en el gimnasio
    fun puedeHacerEjercicio(): Boolean {
        val estado = repository.getGameState()
        return estado.player.energia > 0 && estado.player.peso > 40
    }

    // Para ejecutar la acción
    fun ejecutar(): Resultado {
        val estado = repository.getGameState()

        if (estado.player.energia <= 0) {
            return Resultado(ok = false, motivo = MotivoRechazo.SIN_ENERGIA)
        }
        if (estado.player.peso <= 40) {
            return Resultado(ok = false, motivo = MotivoRechazo.PESO_MINIMO)
        }

        // Hacemos las cuentas
        val nuevoPlayer = estado.player.copy(
            peso = estado.player.peso - 1,
            calorias = maxOf(estado.player.calorias - 100, 0),
            energia = estado.player.energia - 20
        )

        val nuevoEstado = estado.copy(
            player = nuevoPlayer,
            ejercicioHoy = true
        )

        // Guardamos en el repositorio
        repository.saveGameState(nuevoEstado)

        return Resultado(ok = true)
    }
}