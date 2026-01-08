package com.fuuastisb

import com.fuuastisb.config.connectDatabase
import com.fuuastisb.routes.authRoutes
import com.fuuastisb.routes.departmentRoutes
import com.fuuastisb.utils.LocalDateTimeSerializer
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.routing.routing
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import java.time.LocalDateTime


fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    install(ContentNegotiation) {
        json(
            Json {
                serializersModule = SerializersModule {
                    contextual(LocalDateTime::class, LocalDateTimeSerializer)
                }
                prettyPrint = true
                isLenient = true
                ignoreUnknownKeys = true
            }
        )
    }
    connectDatabase()
//    configureSerialization()
    configureRouting()
}


