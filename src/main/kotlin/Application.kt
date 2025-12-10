package com.example

import com.example.config.DatabaseConfig
import io.ktor.server.application.*

fun main(args: Array<String>): Unit = io.ktor.server.netty.EngineMain.main(args)

fun Application.module() {
    try {
        DatabaseConfig.init(environment)
        println("Base de datos conectada exitosamente")
    } catch (e: Exception) {
        println("Error al conectar con la base de datos: ${e.message}")
        e.printStackTrace()
        DatabaseConfig.initSimple()
    }

    configureMonitoring()
    configureSerialization()
    configureRouting()
}
