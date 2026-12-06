package com.practicas.sara.gamegym.domain.model


data class Resultado(
    val ok: Boolean,
    val motivo: MotivoRechazo? = null
)