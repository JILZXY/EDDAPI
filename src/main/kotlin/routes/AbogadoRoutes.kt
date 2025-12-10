package com.example.routes

import com.example.models.Abogado
import com.example.services.AbogadoService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.abogadoRoutes(service: AbogadoService) {
    route("/abogados") {
        post {
            val abogado = call.receive<Abogado>()
            val creado = service.crearAbogado(abogado)
            if (creado != null) {
                call.respond(HttpStatusCode.Created, creado)
            } else {
                call.respond(HttpStatusCode.BadRequest, "Usuario no existe o cédula duplicada")
            }
        }

        get {
            call.respond(service.obtenerTodos())
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@get call.respond(HttpStatusCode.BadRequest)
            val abogado = service.obtenerPorId(id)
            if (abogado != null) {
                call.respond(abogado)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        get("/ordenados/calificacion") {
            call.respond(service.obtenerOrdenadosPorCalificacion())
        }

        get("/filtrar/calificacion/{minima}") {
            val minima = call.parameters["minima"]?.toDoubleOrNull()
                ?: return@get call.respond(HttpStatusCode.BadRequest)
            call.respond(service.buscarPorCalificacionMinima(minima))
        }
    }
}