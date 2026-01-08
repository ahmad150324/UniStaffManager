package com.fuuastisb.routes

import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.HttpStatusCode
import com.fuuastisb.models.request.CreateDesignationRequest
import com.fuuastisb.models.request.UpdateDesignationRequest
import com.fuuastisb.services.DesignationService

fun Route.designationRoutes() {
    val service = DesignationService()

    route("/designations") {

        get {
            call.respond(service.getAllDesignations())
        }

        post {
            try {
                val request = call.receive<CreateDesignationRequest>()
                service.createDesignation(request)
                call.respond(
                    HttpStatusCode.Created,
                    mapOf("message" to "Designation created successfully")
                )
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.Conflict, mapOf("message" to e.message))
            } catch (e: Exception) {
                call.respond(HttpStatusCode.InternalServerError, mapOf("message" to "Unexpected error: ${e.localizedMessage}"))
            }
        }

        put("/{id}") {
            try {
                val id = call.parameters["id"] ?: throw IllegalArgumentException("Missing ID")
                val request = call.receive<UpdateDesignationRequest>()
                service.updateDesignation(id, request)
                call.respond(HttpStatusCode.OK, mapOf("message" to "Designation updated successfully"))
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.Conflict, mapOf("message" to e.message))
            } catch (e: Exception) {
                call.respond(HttpStatusCode.InternalServerError, mapOf("message" to "Unexpected error: ${e.localizedMessage}"))
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
            service.deleteDesignation(id)
            call.respond(HttpStatusCode.OK, mapOf("message" to "Designation deleted successfully"))
        }
    }
}