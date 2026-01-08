package com.fuuastisb.unistaffmanager.data.model.auth

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val success: Boolean,
    val role: String?,
    val message: String
)
