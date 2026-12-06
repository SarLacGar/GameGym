package com.practicas.sara.gamegym.domain.model


enum class MotivoRechazo(val texto: String) {
    PESO_MINIMO("Ya estás en tu peso mínimo"),
    SIN_ENERGIA("Sin energía para entrenar"),
    LLENO("Ya estás lleno"),
    GAME_OVER("La partida ha terminado")
}