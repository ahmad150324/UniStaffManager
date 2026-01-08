package com.fuuastisb.models.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateEmployeeRequest(
    val employeeName: String,
    val fatherName: String,
    val gender: String,

    val designationId: String,
    val designationName: String,
    val scale: String,

    val departmentId: Long,
    val departmentType: String,
    val departmentName: String,

    val domicile: String,
    val cnic: String,

    val dateOfBirth: String? = null,
    val dateOfJoining: String? = null,
    val dateOfLeaving: String? = null,
    val retirementDate: String? = null,

    val qualification: String? = null,
    val researchPaper: String? = null,
    val experience: String? = null,

    val mobileNumber: String,
    val address: String,

    val role: String,
    val employeeStatus: String,
    val status: String? = null,
//    val status: String = "Active",

    val email: String
)
