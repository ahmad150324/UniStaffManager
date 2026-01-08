package com.fuuastisb.models.request

import kotlinx.serialization.Serializable


@kotlinx.serialization.Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@kotlinx.serialization.Serializable
data class ForgotPasswordRequest(
    val email: String
)

@Serializable
data class VerifyOtpRequest(
    val email: String,
    val otp: String
)

@Serializable
data class ResetPasswordRequest(
    val email: String,
    val newPassword: String
)
