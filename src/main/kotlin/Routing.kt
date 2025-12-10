package com.example

import com.example.routes.abogadoRoutes
import com.example.routes.consultaRoutes
import com.example.routes.especialidadRoutes
import com.example.routes.usuarioRoutes
import com.example.services.AbogadoService
import com.example.services.ConsultaService
import com.example.services.EspecialidadService
import com.example.services.UsuarioService
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    val usuarioService = UsuarioService()
    val especialidadService = EspecialidadService()
    val abogadoService = AbogadoService(usuarioService)
    val consultaService = ConsultaService()

    routing {
        get("/") {
            call.respondText("Hello World!")
        }

        usuarioRoutes(usuarioService)
        abogadoRoutes(abogadoService)
        consultaRoutes(consultaService)
        especialidadRoutes(especialidadService)
    }
}
