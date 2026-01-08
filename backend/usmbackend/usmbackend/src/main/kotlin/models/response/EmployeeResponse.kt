package com.fuuastisb.models.response

import kotlinx.serialization.Serializable

@Serializable
data class EmployeeResponse(
    val employeeId: String,
    val employeeName: String,
    val departmentName: String,
    val designationName: String,
    val role: String,
    val employeeStatus: String
)