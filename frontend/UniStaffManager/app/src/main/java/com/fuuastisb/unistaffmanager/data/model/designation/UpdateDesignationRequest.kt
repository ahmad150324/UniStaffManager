package com.fuuastisb.unistaffmanager.data.model.designation

data class UpdateDesignationRequest(
    val designationName: String,
    val scale: String,
    val status: String
)