package com.fuuastisb.models.request

@kotlinx.serialization.Serializable
data class UpdateDepartmentRequest(
    val departmentName: String,
    val departmentType: String,
    val status: String
)
