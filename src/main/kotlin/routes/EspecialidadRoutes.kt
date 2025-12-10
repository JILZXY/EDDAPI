package com.example.routes

import com.example.models.Especialidad
import com.example.services.EspecialidadService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.especialidadRoutes(service: EspecialidadService) {
    route("/especialidades") {
        post {
            val especialidad = call.receive<Especialidad>()
            val creada = service.crear(especialidad)
            call.respond(HttpStatusCode.Created, creada)
        }

        get {
            call.respond(service.obtenerTodas())
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@get call.respond(HttpStatusCode.BadRequest)
            val especialidad = service.obtenerPorId(id)
            if (especialidad != null) {
                call.respond(especialidad)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }
    }
}