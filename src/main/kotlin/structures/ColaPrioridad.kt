package com.example.structures

import com.example.models.Consulta
import java.util.*

class ColaPrioridadConsultas {
    private val cola = PriorityQueue<ConsultaPrioritaria>(compareByDescending { it.prioridad })

    data class ConsultaPrioritaria(
        val consulta: Consulta,
        val prioridad: Int
    )

    fun agregar(consulta: Consulta, prioridad: Int) {
        cola.offer(ConsultaPrioritaria(consulta, prioridad))
    }

    fun obtenerSiguiente(): Consulta? {
        return cola.poll()?.consulta
    }

    fun estaVacia(): Boolean = cola.isEmpty()

    fun tamanio(): Int = cola.size
}