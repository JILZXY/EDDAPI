package com.example.models

import kotlinx.serialization.Serializable
import java.util.*

@Serializable
data class Usuario(
    val id: String = UUID.randomUUID().toString(),
    val nombre: String,
    val email: String,
    val contrasena: String,
    val rolId: Int,
    val localidadId: Int? = null,
    val activo: Boolean = true
)