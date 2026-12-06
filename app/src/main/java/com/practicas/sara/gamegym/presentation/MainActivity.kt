package com.practicas.sara.gamegym.presentation

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.practicas.sara.gamegym.databinding.ActivityMainBinding
import com.practicas.sara.gamegym.presentation.game.GameViewModel
import com.practicas.sara.gamegym.presentation.game.GameViewModelFactory
import com.practicas.sara.gamegym.presentation.GimnasioActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // Instanciamos el ViewModel usando la Factory
    private val viewModel: GameViewModel by viewModels {
        GameViewModelFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        observeUiState()
        setupListeners()
    }

    override fun onResume() {
        super.onResume()
        // Cuando volvemos del gimnasio, recargamos los datos
        viewModel.recargarEstado()
    }
    private fun setupListeners() {
        binding.btnComer.setOnClickListener {
            viewModel.onComer()
        }

        binding.btnSiguienteDia.setOnClickListener {
            viewModel.onSiguienteDia()
        }

        binding.btnIrAlGimnasio.setOnClickListener {
            // Navegación a la segunda Activity (el requisito del ejercicio)
            val intent = Intent(this, GimnasioActivity::class.java)
            startActivity(intent)
        }
    }

    private fun observeUiState() {
        viewModel.uiState.observe(this) { state ->
            // 1. Pintamos los textos
            binding.tvDia.text = "Día: ${state.gameState.dia}"
            binding.tvPeso.text = "Peso: ${state.gameState.player.peso} kg"
            binding.tvCalorias.text = "Calorías: ${state.gameState.player.calorias} kcal"
            binding.tvEnergia.text = "Energía: ${state.gameState.player.energia}"

            // 2. UX: Deshabilitar el botón de comer si está lleno o el juego terminó
            binding.btnComer.isEnabled = viewModel.puedeComer() && !state.gameState.gameOver

            // 3. UX: Mostrar mensaje de error (feedback) o Game Over
            if (state.gameState.gameOver) {
                binding.tvMensaje.text = "¡GAME OVER! Has superado los 100 kilos"
                binding.tvMensaje.visibility = View.VISIBLE
                binding.btnComer.isEnabled = false
                binding.btnSiguienteDia.isEnabled = false
                binding.btnIrAlGimnasio.isEnabled = false
            } else if (state.mensajeError != null) {
                binding.tvMensaje.text = state.mensajeError
                binding.tvMensaje.visibility = View.VISIBLE

            } else {
                binding.tvMensaje.visibility = View.GONE
            }
        }
    }
}