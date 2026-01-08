package com.fuuastisb

import com.fuuastisb.routes.authRoutes
import com.fuuastisb.routes.departmentRoutes
import com.fuuastisb.routes.designationRoutes
import com.fuuastisb.routes.employeeRoutes
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.jetbrains.exposed.sql.*
import org.koin.dsl.module
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun Application.configureRouting() {
    routing {
        authRoutes()
        departmentRoutes()
        designationRoutes()
        employeeRoutes()
    }
}

