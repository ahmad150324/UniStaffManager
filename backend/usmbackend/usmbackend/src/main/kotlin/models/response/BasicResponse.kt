package com.fuuastisb.models.response

import kotlinx.serialization.Serializable

@Serializable
data class BasicResponse(
    val success: Boolean,
    val message: String
)