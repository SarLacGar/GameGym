package com.practicas.sara.gamegym.data.repository

import com.practicas.sara.gamegym.domain.model.GameState
import com.practicas.sara.gamegym.domain.model.Player
import com.practicas.sara.gamegym.domain.repository.GameRepository
//cambiamos de class a object para que guarde el estado al cambiar entre activities
object FakeGameRepository : GameRepository {

    // Estado inicial del juego
    private var gameState = GameState(
        player = Player(
            nombre = "Jugador 1",
            peso = 80,
            calorias = 500,
            energia = 100
        ),
        dia = 1,
        ejercicioHoy = false,
        gameOver = false
    )

    override fun getGameState(): GameState {
        return gameState
    }

    override fun saveGameState(gameState: GameState) {
        this.gameState = gameState
    }
}