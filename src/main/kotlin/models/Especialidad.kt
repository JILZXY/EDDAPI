package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class Especialidad(
    val id: Int,
    val nombreMateria: String
)