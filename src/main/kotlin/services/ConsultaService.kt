package com.example.services

import com.example.models.Consulta
import com.example.structures.ColaPrioridadConsultas
import java.util.*

class ConsultaService {
    private val consultas = mutableListOf<Consulta>()

    private val historialCerradas = Stack<Consulta>()

    private val colaPrioridad = ColaPrioridadConsultas()

    private var contadorId = 1

    fun crearConsulta(consulta: Consulta, prioridad: Int = 2): Consulta {
        val nuevaConsulta = consulta.copy(idConsulta = contadorId++)
        consultas.add(nuevaConsulta)
        colaPrioridad.agregar(nuevaConsulta, prioridad)
        return nuevaConsulta
    }

    fun obtenerTodas(): List<Consulta> = consultas.toList()

    fun obtenerPorId(id: Int): Consulta? {
        return consultas.find { it.idConsulta == id }
    }

    fun cerrarConsulta(id: Int): Boolean {
        val consulta = consultas.find { it.idConsulta == id } ?: return false
        val index = consultas.indexOf(consulta)

        val consultaCerrada = consulta.copy(estado = "CERRADA")
        consultas[index] = consultaCerrada
        historialCerradas.push(consultaCerrada)

        return true
    }

    fun obtenerUltimaCerrada(): Consulta? {
        return if (historialCerradas.isEmpty()) null else historialCerradas.peek()
    }

    fun obtenerSiguienteConsulta(): Consulta? {
        return colaPrioridad.obtenerSiguiente()
    }

    fun obtenerConsultasAbiertas(): List<Consulta> {
        return consultas.filter { it.estado == "ABIERTA" }
    }
}