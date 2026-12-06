package com.practicas.sara.gamegym.presentation.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.practicas.sara.gamegym.di.AppContainer

class GameViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        // Simplemente cogemos lo que ya está creado en el AppContainer
        return GameViewModel(
            getEstadoUseCase = AppContainer.getEstadoUseCase,
            comerUseCase = AppContainer.comerUseCase,
            hacerEjercicioUseCase = AppContainer.hacerEjercicioUseCase,
            siguienteDiaUseCase = AppContainer.siguienteDiaUseCase
        ) as T
    }
}