package com.example.services

import com.example.models.Especialidad

class EspecialidadService {
    private val especialidades = mutableMapOf<Int, Especialidad>()

    private var contadorId = 1

    init {
        especialidades[1] = Especialidad(1, "Derecho Civil")
        especialidades[2] = Especialidad(2, "Derecho Penal")
        especialidades[3] = Especialidad(3, "Derecho Laboral")
        especialidades[4] = Especialidad(4, "Derecho Mercantil")
        contadorId = 5
    }

    fun crear(especialidad: Especialidad): Especialidad {
        val nueva = especialidad.copy(id = contadorId++)
        especialidades[nueva.id] = nueva
        return nueva
    }

    fun obtenerPorId(id: Int): Especialidad? {
        return especialidades[id]
    }

    fun obtenerTodas(): List<Especialidad> {
        return especialidades.values.toList()
    }

    fun existeId(id: Int): Boolean {
        return especialidades.containsKey(id)
    }
}