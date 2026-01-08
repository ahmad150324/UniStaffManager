package com.fuuastisb.models.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateDesignationRequest(
    val designationId: String,   // ACAD_01, ADMIN_01, etc.
    val designationName: String,
    val scale: String            // Must be numeric string 1-22
)