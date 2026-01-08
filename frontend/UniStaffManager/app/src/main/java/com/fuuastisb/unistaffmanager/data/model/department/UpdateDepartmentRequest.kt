package com.fuuastisb.unistaffmanager.data.model.department

data class UpdateDepartmentRequest(
    val departmentName: String,
    val departmentType: String,
    val status: String
)