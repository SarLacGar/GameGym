package com.practicas.sara.gamegym.domain.repository


import com.practicas.sara.gamegym.domain.model.GameState


//Esta clase sería el contrato del Juego
interface GameRepository {
    //obtener el estado actual del juego (getGameState) que devuelve un objeto de tipo GameState
    fun getGameState(): GameState

    // guardar un nuevo estado (saveGameState) recibiendo un GameState como parámetro."
    fun saveGameState(gameState: GameState)
}