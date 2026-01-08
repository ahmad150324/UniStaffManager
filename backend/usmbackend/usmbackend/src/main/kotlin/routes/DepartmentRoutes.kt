package com.fuuastisb.routes

import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import com.fuuastisb.models.request.CreateDepartmentRequest
import com.fuuastisb.models.request.UpdateDepartmentRequest
import com.fuuastisb.services.DepartmentService
import io.ktor.http.HttpStatusCode

fun Route.departmentRoutes() {

    val service = DepartmentService()

    route("/departments") {

        // 🔹 GET all departments
        get {
            call.respond(service.getAllDepartments())
        }

        // 🔹 CREATE department
        post {
            try {
                val request = call.receive<CreateDepartmentRequest>()
                service.createDepartment(request)
                call.respond(
                    HttpStatusCode.Created,
                    mapOf("message" to "Department created successfully")
                )
            } catch (e: IllegalArgumentException) {
                call.respond(
                    HttpStatusCode.Conflict, // 409 for duplicate
                    mapOf("message" to e.message)
                )
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.InternalServerError,
                    mapOf("message" to "Unexpected error: ${e.localizedMessage}")
                )
            }
        }

        // 🔹 UPDATE department (Long ID)
        put("/{id}") {
            try {
                val id = call.parameters["id"]?.toLongOrNull()
                    ?: return@put call.respond(
                        HttpStatusCode.BadRequest,
                        mapOf("message" to "Invalid department ID")
                    )

                val request = call.receive<UpdateDepartmentRequest>()
                service.updateDepartment(id, request)

                call.respond(
                    HttpStatusCode.OK,
                    mapOf("message" to "Department updated successfully")
                )
            } catch (e: IllegalArgumentException) {
                call.respond(
                    HttpStatusCode.Conflict,
                    mapOf("message" to e.message)
                )
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.InternalServerError,
                    mapOf("message" to "Unexpected error: ${e.localizedMessage}")
                )
            }
        }

        // 🔹 DELETE department (Long ID)
        delete("/{id}") {
            try {
                val id = call.parameters["id"]?.toLongOrNull()
                    ?: return@delete call.respond(
                        HttpStatusCode.BadRequest,
                        mapOf("message" to "Invalid department ID")
                    )

                service.deleteDepartment(id)

                call.respond(
                    HttpStatusCode.OK,
                    mapOf("message" to "Department deleted successfully")
                )
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.InternalServerError,
                    mapOf("message" to "Unexpected error: ${e.localizedMessage}")
                )
            }
        }
    }
}
