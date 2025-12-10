package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class Abogado(
    val idAbogado: Int,
    val idUsuario: String,
    val cedulaProfesional: String,
    val biografia: String? = null,
    val calificacionPromedio: Double = 0.0,
    val especialidades: List<Int> = emptyList()
)