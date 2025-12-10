package com.example.routes

import com.example.models.Usuario
import com.example.services.UsuarioService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.usuarioRoutes(service: UsuarioService) {
    route("/usuarios") {
        post {
            val usuario = call.receive<Usuario>()
            val creado = service.crearUsuario(usuario)
            call.respond(HttpStatusCode.Created, creado)
        }

        get {
            call.respond(service.obtenerTodos())
        }

        get("/{id}") {
            val id = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            val usuario = service.obtenerPorId(id)
            if (usuario != null) {
                call.respond(usuario)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        get("/email/{email}") {
            val email = call.parameters["email"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            val usuario = service.obtenerPorEmail(email)
            if (usuario != null) {
                call.respond(usuario)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }
    }
}