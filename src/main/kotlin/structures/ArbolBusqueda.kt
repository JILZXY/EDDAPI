package com.example.structures

class NodoAbogado(
    val idAbogado: Int,
    val calificacion: Double,
    var izquierda: NodoAbogado? = null,
    var derecha: NodoAbogado? = null
)

class ArbolAbogados {
    private var raiz: NodoAbogado? = null

    fun insertar(idAbogado: Int, calificacion: Double) {
        raiz = insertarRecursivo(raiz, idAbogado, calificacion)
    }

    private fun insertarRecursivo(nodo: NodoAbogado?, idAbogado: Int, calificacion: Double): NodoAbogado {
        if (nodo == null) {
            return NodoAbogado(idAbogado, calificacion)
        }

        if (calificacion < nodo.calificacion) {
            nodo.izquierda = insertarRecursivo(nodo.izquierda, idAbogado, calificacion)
        } else {
            nodo.derecha = insertarRecursivo(nodo.derecha, idAbogado, calificacion)
        }

        return nodo
    }

    fun obtenerOrdenadosPorCalificacion(): List<Int> {
        val resultado = mutableListOf<Int>()
        recorridoInverso(raiz, resultado)
        return resultado
    }

    private fun recorridoInverso(nodo: NodoAbogado?, lista: MutableList<Int>) {
        if (nodo != null) {
            recorridoInverso(nodo.derecha, lista)
            lista.add(nodo.idAbogado)
            recorridoInverso(nodo.izquierda, lista)
        }
    }

    fun buscarPorCalificacionMinima(minima: Double): List<Int> {
        val resultado = mutableListOf<Int>()
        buscarRecursivo(raiz, minima, resultado)
        return resultado
    }

    private fun buscarRecursivo(nodo: NodoAbogado?, minima: Double, lista: MutableList<Int>) {
        if (nodo == null) return

        if (nodo.calificacion >= minima) {
            buscarRecursivo(nodo.izquierda, minima, lista)
            lista.add(nodo.idAbogado)
        }
        buscarRecursivo(nodo.derecha, minima, lista)
    }
}
