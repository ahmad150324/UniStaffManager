package com.fuuastisb.unistaffmanager.data.model.designation

data class CreateDesignationRequest(
    val designationId: String,
    val designationName: String,
    val scale: String
)