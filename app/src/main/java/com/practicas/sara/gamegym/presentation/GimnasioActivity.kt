package com.practicas.sara.gamegym.presentation

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.practicas.sara.gamegym.databinding.ActivityGimnasioBinding
import com.practicas.sara.gamegym.presentation.game.GameViewModel
import com.practicas.sara.gamegym.presentation.game.GameViewModelFactory

class GimnasioActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGimnasioBinding

    // Usamos la misma Factory para obtener el mismo ViewModel
    private val viewModel: GameViewModel by viewModels {
        GameViewModelFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGimnasioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        observeUiState()
        setupListeners()
    }
    override fun onResume() {
        super.onResume()
        viewModel.recargarEstado()
    }
    private fun setupListeners() {
        binding.btnHacerEjercicio.setOnClickListener {
            viewModel.onHacerEjercicio()
        }

        binding.btnVolver.setOnClickListener {
            // Cierra esta Activity y vuelve a la MainActivity
            finish()
        }
    }

    private fun observeUiState() {
        viewModel.uiState.observe(this) { state ->
            // Pintamos los datos actuales
            binding.tvPesoGimnasio.text = "Peso: ${state.gameState.player.peso} kg"
            binding.tvCaloriasGimnasio.text = "Calorías: ${state.gameState.player.calorias} kcal"
            binding.tvEnergiaGimnasio.text = "Energía: ${state.gameState.player.energia}"

            // UX: Deshabilitar si no hay energía o ya está en peso mínimo
            binding.btnHacerEjercicio.isEnabled = viewModel.puedeHacerEjercicio() && !state.gameState.gameOver

            // Mostrar mensajes
            if (state.gameState.gameOver) {
                binding.tvMensajeGimnasio.text = "¡GAME OVER! Has engordado demasiado."
                binding.tvMensajeGimnasio.visibility = View.VISIBLE
                binding.btnHacerEjercicio.isEnabled = false
            } else if (state.mensajeError != null) {
                binding.tvMensajeGimnasio.text = state.mensajeError
                binding.tvMensajeGimnasio.visibility = View.VISIBLE
            } else {
                binding.tvMensajeGimnasio.visibility = View.GONE
            }
        }
    }
}