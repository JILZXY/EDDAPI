package com.example.routes

import com.example.models.Consulta
import com.example.services.ConsultaService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.consultaRoutes(service: ConsultaService) {
    route("/consultas") {
        post {
            val consulta = call.receive<Consulta>()
            val prioridad = call.request.queryParameters["prioridad"]?.toIntOrNull() ?: 2
            val creada = service.crearConsulta(consulta, prioridad)
            call.respond(HttpStatusCode.Created, creada)
        }

        get {
            call.respond(service.obtenerTodas())
        }

        get("/abiertas") {
            call.respond(service.obtenerConsultasAbiertas())
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@get call.respond(HttpStatusCode.BadRequest)
            val consulta = service.obtenerPorId(id)
            if (consulta != null) {
                call.respond(consulta)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        patch("/{id}/cerrar") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@patch call.respond(HttpStatusCode.BadRequest)
            if (service.cerrarConsulta(id)) {
                call.respond(HttpStatusCode.OK, "Consulta cerrada")
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        get("/historial/ultima") {
            val consulta = service.obtenerUltimaCerrada()
            if (consulta != null) {
                call.respond(consulta)
            } else {
                call.respond(HttpStatusCode.NotFound, "No hay consultas cerradas")
            }
        }

        get("/siguiente/atender") {
            val consulta = service.obtenerSiguienteConsulta()
            if (consulta != null) {
                call.respond(consulta)
            } else {
                call.respond(HttpStatusCode.NotFound, "No hay consultas pendientes")
            }
        }
    }
}