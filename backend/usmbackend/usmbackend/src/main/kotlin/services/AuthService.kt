package com.fuuastisb.services

import com.fuuastisb.db.tables.UsersTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq

import com.fuuastisb.db.tables.OtpCodesTable
import com.fuuastisb.models.response.LoginResponse
import com.fuuastisb.utils.generateOtp
import com.fuuastisb.utils.sendOtpEmail
import com.fuuastisb.utils.PasswordUtils
import java.time.LocalDateTime
import java.time.Duration
import com.fuuastisb.models.response.BasicResponse
import com.fuuastisb.models.request.ChangePasswordRequest


class AuthService {

    fun login(email: String, password: String): LoginResponse =
        transaction {
            val user = UsersTable.selectAll()
                .where { UsersTable.email eq email }
                .singleOrNull()

            if (user == null || !PasswordUtils.verify(password, user[UsersTable.password])) {
                LoginResponse(false, message = "Invalid credentials")
            } else {
                LoginResponse(
                    true,
                    role = user[UsersTable.role],
                    message = "Login successful"
                )
            }
        }

    fun sendOtp(email: String) {
        val otp = generateOtp()

        transaction {
            OtpCodesTable.deleteWhere { OtpCodesTable.email eq email }

            OtpCodesTable.insert {
                it[OtpCodesTable.email] = email
                it[OtpCodesTable.otp] = otp
                it[createdAt] = LocalDateTime.now()
            }
        }

        sendOtpEmail(email, otp)
    }

    fun verifyOtp(email: String, otp: String): Boolean =
        transaction {
            OtpCodesTable.selectAll()
                .where { (OtpCodesTable.email eq email) and (OtpCodesTable.otp eq otp) }
                .singleOrNull()
                ?.let {
                    val createdTime = it[OtpCodesTable.createdAt]
                    Duration.between(createdTime, LocalDateTime.now()).toMinutes() <= 5
                } ?: false
        }


//    fun resetPassword(email: String, newPassword: String): Boolean =
//        transaction {
//            Users.update({ Users.email eq email }) {
//                it[password] = newPassword
//            } > 0
//        }
//
//    fun changePassword(request: ChangePasswordRequest): BasicResponse {
//
//        return transaction {
//
//            val userRow = Users
//                .selectAll()
//                .where { Users.email eq request.email }
//                .singleOrNull()
//
//
//            if (userRow == null) {
//                return@transaction BasicResponse(
//                    success = false,
//                    message = "User not found"
//                )
//            }
//
//            val dbPassword = userRow[Users.password]
//
//            if (dbPassword != request.oldPassword) {
//                return@transaction BasicResponse(
//                    success = false,
//                    message = "Old Password is incorrect"
//                )
//            }
//
//            if (request.newPassword != request.confirmPassword) {
//                return@transaction BasicResponse(
//                    success = false,
//                    message = "New password and confirm password don't match"
//                )
//            }
//
//            Users.update(
//                { Users.email eq request.email }
//            ) {
//                it[password] = request.newPassword
//            }
//
//            BasicResponse(
//                success = true,
//                message = "Password is changed"
//            )
//        }
//    }

    fun resetPassword(email: String, newPassword: String): BasicResponse =
        transaction {
            // 🔹 Validate complexity before resetting
            if (!PasswordUtils.isValid(newPassword)) {
                return@transaction BasicResponse(
                    false,
                    "Password must be 6+ chars with lowercase, uppercase, digit, and symbol."
                )
            }

            val updated = UsersTable.update({ UsersTable.email eq email }) {
                it[password] = PasswordUtils.hash(newPassword) // 🔹 Hash the new password
            }

            if (updated > 0) {
                BasicResponse(true, "Password reset successful")
            } else {
                BasicResponse(false, "User not found")
            }
        }

    fun changePassword(request: ChangePasswordRequest): BasicResponse {
        return transaction {
            val userRow = UsersTable
                .selectAll()
                .where { UsersTable.email eq request.email }
                .singleOrNull()

            if (userRow == null) {
                return@transaction BasicResponse(false, "User not found")
            }

            // 🔹 Verify the OLD password hash
            if (!PasswordUtils.verify(request.oldPassword, userRow[UsersTable.password])) {
                return@transaction BasicResponse(false, "Old Password is incorrect")
            }

            // 🔹 Check if passwords match
            if (request.newPassword != request.confirmPassword) {
                return@transaction BasicResponse(false, "Passwords and Confirm password do not match")
            }

            // 🔹 Validate complexity of NEW password
            if (!PasswordUtils.isValid(request.newPassword)) {
                return@transaction BasicResponse(
                    false,
                    "New password must contain 6+ chars with lowercase, uppercase, digit, and symbol."
                )
            }

            UsersTable.update({ UsersTable.email eq request.email }) {
                it[password] = PasswordUtils.hash(request.newPassword) // 🔹 Store hashed new password
            }

            BasicResponse(true, "Password changed sucessfully")
        }
    }

}

