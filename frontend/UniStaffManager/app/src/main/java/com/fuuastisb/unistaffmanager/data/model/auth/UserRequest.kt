package com.fuuastisb.unistaffmanager.data.model.auth

data class UserRequest(
    val email: String,
    val password: String,
    val role: String
)

