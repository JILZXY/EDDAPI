package com.example.services

import com.example.models.Usuario

class UsuarioService {
    private val usuariosActivos = mutableListOf<Usuario>()

    private val usuariosPorEmail = mutableMapOf<String, Usuario>()

    fun crearUsuario(usuario: Usuario): Usuario {
        usuariosActivos.add(usuario)
        usuariosPorEmail[usuario.email] = usuario
        return usuario
    }

    fun obtenerPorEmail(email: String): Usuario? {
        return usuariosPorEmail[email]
    }

    fun obtenerTodos(): List<Usuario> = usuariosActivos.toList()

    fun obtenerPorId(id: String): Usuario? {
        return usuariosActivos.find { it.id == id }
    }
}