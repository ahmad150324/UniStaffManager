package com.fuuastisb.routes

import com.fuuastisb.db.tables.UsersTable
import com.fuuastisb.models.request.LoginRequest
import com.fuuastisb.services.AuthService
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*

import com.fuuastisb.models.request.*
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction

fun Route.authRoutes() {

    val service = AuthService()

    post("/login") {
        val req = call.receive<LoginRequest>()
        call.respond(service.login(req.email, req.password))
    }

    post("/forgot-password") {

        val req = call.receive<ForgotPasswordRequest>()

        val userExists = transaction {
            UsersTable.selectAll()
                .where { UsersTable.email eq req.email }
                .count() > 0
        }

        if (!userExists) {
            call.respond(
                HttpStatusCode.BadRequest,
                mapOf("message" to "Email not registered")
            )
            return@post
        }

        service.sendOtp(req.email)

        call.respond(
            mapOf("message" to "OTP sent to email")
        )
    }


    post("/verify-otp") {
        val req = call.receive<VerifyOtpRequest>()

        if (service.verifyOtp(req.email, req.otp)) {
            call.respond(mapOf("message" to "OTP verified"))
        } else {
            call.respond(HttpStatusCode.BadRequest, mapOf("message" to "Invalid or expired OTP"))
        }
    }

//    post("/reset-password") {
//        val req = call.receive<ResetPasswordRequest>()
//
//        if (service.resetPassword(req.email, req.newPassword)) {
//            call.respond(mapOf("message" to "Password reset successful"))
//        } else {
//            call.respond(HttpStatusCode.BadRequest, mapOf("message" to "User not found"))
//        }
//    }
    post("/reset-password") {
        val req = call.receive<ResetPasswordRequest>()
        val result = service.resetPassword(req.email, req.newPassword)

        if (result.success) {
            call.respond(HttpStatusCode.OK, result)
        } else {
            call.respond(HttpStatusCode.BadRequest, result)
        }
    }

    post("/change-password") {
        val request = call.receive<ChangePasswordRequest>()
        val response = service.changePassword(request)

        if (response.success) {
            call.respond(HttpStatusCode.OK, response)
        } else {
            call.respond(HttpStatusCode.BadRequest, response)
        }
    }
}

