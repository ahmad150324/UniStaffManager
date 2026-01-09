package com.fuuastisb.routes

import com.fuuastisb.models.request.CreateEmployeeRequest
import com.fuuastisb.models.request.UpdateEmployeeRequest
import com.fuuastisb.models.response.BasicResponse
import com.fuuastisb.services.EmployeeService
import io.ktor.http.HttpStatusCode
import io.ktor.http.content.PartData
import io.ktor.http.content.forEachPart
import io.ktor.http.content.streamProvider
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.employeeRoutes() {

    val employeeService = EmployeeService()

    route("/employees") {

        /**
         * GET /employees
         * GET /employees?search=abc
         *
         * Default  -> returns all employees
         * With search -> returns filtered employees (id, name, department)
         */
        get {
            try {
                val search = call.request.queryParameters["search"]
                val employees = employeeService.getEmployees(search)

                call.respond(
                    HttpStatusCode.OK,
                    employees
                )
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.InternalServerError,
                    BasicResponse(
                        success = false,
                        message = e.message ?: "Failed to fetch employees"
                    )
                )
            }
        }

//        post {
//            try {
//                val request = call.receive<CreateEmployeeRequest>()
//                employeeService.createEmployee(request)
//
//                call.respond(
//                    HttpStatusCode.Created,
//                    BasicResponse(
//                        success = true,
//                        message = "Employee created successfully"
//                    )
//                )
//            } catch (e: IllegalArgumentException) {
//                    call.respond(
//                        HttpStatusCode.BadRequest,
//                        mapOf("message" to e.message)
//                    )
//            } catch (e: Exception) {
//                e.printStackTrace()
//                call.respond(
//                    HttpStatusCode.InternalServerError,
//                    BasicResponse(
//                        success = false,
//                        message = "Failed to create employee"
//                    )
//                )
//            }
//        }

        post {
            try {
                val multipart = call.receiveMultipart()
                val formData = mutableMapOf<String, String>()
                var imageBytes: ByteArray? = null
                var imageName: String? = null
                var imageContentType: String? = null

//                multipart.forEachPart { part ->
//                    when (part) {
//                        is PartData.FormItem -> {
//                            if (part.name != null) {
//                                formData[part.name!!] = part.value
//                            }
//                        }
//
//                        is PartData.FileItem -> {
//                            if (part.name == "profileImage") {
//                                imageName = part.originalFileName
//                                imageBytes = part.streamProvider().readBytes()
//                            }
//                        }
//
//                        else -> {}
//                    }
//                    part.dispose()
//                }

                multipart.forEachPart { part ->
                    when (part) {
                        is PartData.FileItem -> {
                            if (part.name == "profileImage") {
                                imageBytes = part.streamProvider().readBytes()
                                imageContentType = part.contentType?.toString()
                            }
                        }
                        is PartData.FormItem -> {
                            formData[part.name!!] = part.value
                        }
                        else -> {}
                    }
                    part.dispose()
                }

                employeeService.createEmployeeMultipart(
                    formData = formData,
                    imageBytes = imageBytes,
                    imageContentType = imageContentType
                )

                call.respond(
                    HttpStatusCode.Created,
                    BasicResponse(
                        success = true,
                        message = "Employee created successfully"
                    )
                )

            } catch (e: IllegalArgumentException) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    mapOf("message" to e.message)
                )

            } catch (e: Exception) {
                e.printStackTrace()
                call.respond(
                    HttpStatusCode.InternalServerError,
                    mapOf("message" to "Failed to create employee")
                )
            }
        }


//        put("/{id}") {
//            try {
//                val id = call.parameters["id"]
//                    ?: return@put call.respond(
//                        HttpStatusCode.BadRequest,
//                        mapOf("message" to "Employee ID is required")
//                    )
//
//                val request = call.receive<UpdateEmployeeRequest>()
//                employeeService.updateEmployee(id, request)
//
//                call.respond(
//                    HttpStatusCode.OK,
//                    mapOf("message" to "Employee updated successfully")
//                )
//
//            } catch (e: IllegalArgumentException) {
//                // Validation errors (email, CNIC, format, etc.)
//                call.respond(
//                    HttpStatusCode.BadRequest,
//                    mapOf("message" to e.message)
//                )
//
//            } catch (e: IllegalStateException) {
//                // 🔥 ROLE CONFLICTS: IC, VC, Registrar, HOD, Director
//                call.respond(
//                    HttpStatusCode.Conflict, // 409 is correct here
//                    mapOf("message" to e.message)
//                )
//
//            } catch (e: Exception) {
//                e.printStackTrace()
//                call.respond(
//                    HttpStatusCode.InternalServerError,
//                    mapOf("message" to "Failed to update employee")
//                )
//            }
//        }

        put("/{id}") {
            try {
                val employeeId = call.parameters["id"]
                    ?: return@put call.respond(
                        HttpStatusCode.BadRequest,
                        mapOf("message" to "Employee ID is required")
                    )

                val multipart = call.receiveMultipart()
                val formData = mutableMapOf<String, String>()
                var imageBytes: ByteArray? = null
                var imageName: String? = null
                var imageContentType: String? = null

                multipart.forEachPart { part ->
                    when (part) {
                        is PartData.FileItem -> {
                            if (part.name == "profileImage") {
                                imageBytes = part.streamProvider().readBytes()
                                imageContentType = part.contentType?.toString()
                            }
                        }
                        is PartData.FormItem -> {
                            formData[part.name!!] = part.value
                        }
                        else -> {}
                    }
                    part.dispose()
                }


                employeeService.updateEmployeeMultipart(
                    employeeId = employeeId,
                    formData = formData,
                    imageBytes = imageBytes,
                    imageContentType = imageContentType
                )

                call.respond(
                    HttpStatusCode.OK,
                    mapOf("message" to "Employee updated successfully")
                )

            } catch (e: IllegalArgumentException) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    mapOf("message" to e.message)
                )

            } catch (e: IllegalStateException) {
                call.respond(
                    HttpStatusCode.Conflict,
                    mapOf("message" to e.message)
                )

            } catch (e: Exception) {
                e.printStackTrace()
                call.respond(
                    HttpStatusCode.InternalServerError,
                    mapOf("message" to "Failed to update employee")
                )
            }
        }


        delete("/{id}") {
            try {
                val employeeId = call.parameters["id"]
                    ?: return@delete call.respond(
                        HttpStatusCode.BadRequest,
                        BasicResponse(false, "Employee ID is required")
                    )

                employeeService.deleteEmployee(employeeId)

                call.respond(
                    HttpStatusCode.OK,
                    BasicResponse(
                        success = true,
                        message = "Employee deleted successfully"
                    )
                )
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.InternalServerError,
                    BasicResponse(
                        success = false,
                        message = "Failed to delete employee"
                    )
                )
            }
        }
    }
}
