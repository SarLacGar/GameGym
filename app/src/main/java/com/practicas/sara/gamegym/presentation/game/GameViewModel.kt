package com.practicas.sara.gamegym.presentation.game

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.practicas.sara.gamegym.domain.usecase.ComerUseCase
import com.practicas.sara.gamegym.domain.usecase.GetEstadoUseCase
import com.practicas.sara.gamegym.domain.usecase.HacerEjercicioUseCase
import com.practicas.sara.gamegym.domain.usecase.SiguienteDiaUseCase

class GameViewModel(
    private val getEstadoUseCase: GetEstadoUseCase,
    private val comerUseCase: ComerUseCase,
    private val hacerEjercicioUseCase: HacerEjercicioUseCase,
    private val siguienteDiaUseCase: SiguienteDiaUseCase
) : ViewModel() {

    // El LiveData que observará la Activity
    private val _uiState = MutableLiveData<GameUiState>()
    val uiState: LiveData<GameUiState> = _uiState

    init {
        // Cargamos el estado inicial al arrancar
        refrescarEstado()
    }

    // --- ACCIONES DE LA UI ---

    fun onComer() {
        val resultado = comerUseCase.ejecutar()
        if (resultado.ok) {
            refrescarEstado()
        } else {
            mostrarError(resultado.motivo?.texto)
        }
    }

    fun onHacerEjercicio() {
        val resultado = hacerEjercicioUseCase.ejecutar()
        if (resultado.ok) {
            refrescarEstado()
        } else {
            mostrarError(resultado.motivo?.texto)
        }
    }

    fun onSiguienteDia() {
        val resultado = siguienteDiaUseCase.ejecutar()
        if (resultado.ok) {
            refrescarEstado()
        } else {
            mostrarError(resultado.motivo?.texto)
        }
    }

    // --- CONSULTAS PARA LOS BOTONES (Habilitar/Deshabilitar) ---

    fun puedeComer(): Boolean = comerUseCase.puedeComer()
    fun puedeHacerEjercicio(): Boolean = hacerEjercicioUseCase.puedeHacerEjercicio()

    // --- MÉTODOS PRIVADOS ---

    private fun refrescarEstado() {
        val estadoActual = getEstadoUseCase.ejecutar()
        _uiState.value = GameUiState(
            gameState = estadoActual,
            mensajeError = null // Limpiamos errores al refrescar
        )
    }

    private fun mostrarError(mensaje: String?) {
        _uiState.value = _uiState.value?.copy(mensajeError = mensaje)
    }

    // Añade esta función pública
    fun recargarEstado() {
        refrescarEstado()
    }
}