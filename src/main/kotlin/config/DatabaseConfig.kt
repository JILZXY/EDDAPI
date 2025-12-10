package com.example.config

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import io.ktor.server.application.*
import org.jetbrains.exposed.sql.Database

object DatabaseConfig {

    fun init(environment: ApplicationEnvironment) {
        val dbConfig = environment.config.config("database")
        val config = HikariConfig().apply {
            driverClassName = dbConfig.property("driverClassName").getString()
            jdbcUrl = dbConfig.property("jdbcURL").getString()
            username = dbConfig.property("user").getString()
            password = dbConfig.property("password").getString()
            maximumPoolSize = dbConfig.property("maxPoolSize").getString().toInt()

            // Configuraciones adicionales
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"
            validate()
        }

        Database.connect(HikariDataSource(config))
    }

    fun initSimple(
        url: String = "jdbc:postgresql://localhost:5432/legal_consult_db",
        driver: String = "org.postgresql.Driver",
        user: String = "postgres",
        password: String = "tu_password"
    ) {
        Database.connect(
            url = url,
            driver = driver,
            user = user,
            password = password
        )
    }
}
