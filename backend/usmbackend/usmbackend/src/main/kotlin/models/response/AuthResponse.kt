package com.fuuastisb.models.response

@kotlinx.serialization.Serializable
data class LoginResponse(
    val success: Boolean,
    val role: String? = null,
    val message: String
)


