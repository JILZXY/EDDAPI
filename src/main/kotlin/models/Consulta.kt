package com.example.models

import kotlinx.serialization.Serializable

enum class EstadoConsulta {
    ABIERTA, ATENDIDA, CERRADA
}

@Serializable
data class Consulta(
    val idConsulta: Int,
    val idUsuario: String,
    val titulo: String,
    val pregunta: String,
    val esPrivada: Boolean = false,
    val estado: String = "ABIERTA",
    val especialidadesIds: List<Int> = emptyList()
)