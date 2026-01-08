package com.fuuastisb.unistaffmanager.data.model.auth

data class ResetPasswordRequest(
    val email: String,
    val newPassword: String
)