package com.fuuastisb.models.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateEmployeeRequest(
    val employeeId: String,
    val employeeName: String,
    val fatherName: String,
    val gender: String,

    val email: String,
    val password: String,
    val role: String,

    val designationId: String,
    val designationName: String,
    val scale: String,

    val departmentId: Long,
    val departmentType: String,
    val departmentName: String,

    val cnic: String,
    val mobileNumber: String,
    val address: String,
    val domicile: String,

    val dateOfBirth: String? = null,
    val dateOfJoining: String? = null,
    val dateOfLeaving: String? = null,      // 🔥 FIX
    val retirementDate: String? = null,     // 🔥 FIX

    val qualification: String? = null,
    val researchPaper: String? = null,      // 🔥 FIX
    val experience: String? = null,

    val employeeStatus: String

//    val status: String
)
