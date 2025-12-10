package com.example.services

import com.example.models.Abogado
import com.example.structures.ArbolAbogados


class AbogadoService(private val usuarioService: UsuarioService) {
    private val abogados = mutableListOf<Abogado>()

    private val arbolCalificaciones = ArbolAbogados()

    private val cedulasRegistradas = mutableSetOf<String>()

    private var contadorId = 1

    fun crearAbogado(abogado: Abogado): Abogado? {
        val usuario = usuarioService.obtenerPorId(abogado.idUsuario) ?: return null

        if (cedulasRegistradas.contains(abogado.cedulaProfesional)) {
            return null
        }

        val nuevoAbogado = abogado.copy(idAbogado = contadorId++)
        abogados.add(nuevoAbogado)
        cedulasRegistradas.add(nuevoAbogado.cedulaProfesional)
        arbolCalificaciones.insertar(nuevoAbogado.idAbogado, nuevoAbogado.calificacionPromedio)

        return nuevoAbogado
    }

    fun obtenerTodos(): List<Abogado> = abogados.toList()

    fun obtenerPorId(id: Int): Abogado? {
        return abogados.find { it.idAbogado == id }
    }

    fun obtenerOrdenadosPorCalificacion(): List<Abogado> {
        val idsOrdenados = arbolCalificaciones.obtenerOrdenadosPorCalificacion()
        return idsOrdenados.mapNotNull { id -> abogados.find { it.idAbogado == id } }
    }

    fun buscarPorCalificacionMinima(minima: Double): List<Abogado> {
        val ids = arbolCalificaciones.buscarPorCalificacionMinima(minima)
        return ids.mapNotNull { id -> abogados.find { it.idAbogado == id } }
    }

    fun actualizarCalificacion(id: Int, nuevaCalificacion: Double): Boolean {
        val index = abogados.indexOfFirst { it.idAbogado == id }
        if (index != -1) {
            abogados[index] = abogados[index].copy(calificacionPromedio = nuevaCalificacion)
            return true
        }
        return false
    }
}