package com.fuuastisb.models.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateDesignationRequest(
    val designationName: String,
    val scale: String,
    val status: String
)