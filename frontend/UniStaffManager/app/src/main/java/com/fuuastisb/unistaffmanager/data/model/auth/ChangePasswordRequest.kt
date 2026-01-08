package com.fuuastisb.unistaffmanager.data.model.auth

data class ChangePasswordRequest(
    val email: String,
    val oldPassword: String,
    val newPassword: String,
    val confirmPassword: String
)
