package com.fuuastisb.models.response

import kotlinx.serialization.Serializable

@Serializable
data class DesignationResponse(
    val designationId: String,
    val designationName: String,
    val scale: String,
    val status: String
)