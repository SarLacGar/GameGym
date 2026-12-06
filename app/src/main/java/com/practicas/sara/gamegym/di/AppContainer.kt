package com.practicas.sara.gamegym.di

import com.practicas.sara.gamegym.data.repository.FakeGameRepository
import com.practicas.sara.gamegym.domain.usecase.ComerUseCase
import com.practicas.sara.gamegym.domain.usecase.GetEstadoUseCase
import com.practicas.sara.gamegym.domain.usecase.HacerEjercicioUseCase
import com.practicas.sara.gamegym.domain.usecase.SiguienteDiaUseCase

object AppContainer {

    // 1. El repositorio (que ahora es un 'object')
    val gameRepository = FakeGameRepository

    // 2. Los Casos de Uso, a los que les pasamos el repositorio
    val getEstadoUseCase = GetEstadoUseCase(gameRepository)
    val comerUseCase = ComerUseCase(gameRepository)
    val hacerEjercicioUseCase = HacerEjercicioUseCase(gameRepository)
    val siguienteDiaUseCase = SiguienteDiaUseCase(gameRepository)
}