package com.fuuastisb.models.request

@kotlinx.serialization.Serializable
data class CreateDepartmentRequest(
    val departmentName: String,
    val departmentType: String
)
