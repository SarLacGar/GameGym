package com.practicas.sara.gamegym.domain.model


data class Player(
    val nombre: String = "Jugador",
    val peso: Int = 80,
    val calorias: Int = 500,
    val energia: Int = 100
)