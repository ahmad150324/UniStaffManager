package com.fuuastisb.unistaffmanager.data.model.employee

import kotlinx.serialization.Serializable

//@Serializable
//data class UpdateEmployeeRequest(
//
//    val employeeName: String,
//    val fatherName: String,
//    val gender: String,
//
//    val email: String,
//    val role: String,
//    val employeeStatus: String,
//
//    val designationId: String,
//    val designationName: String,
//    val scale: String,
//
//    val departmentId: Long,
//    val departmentType: String,
//    val departmentName: String,
//
//    val domicile: String,
//    val cnic: String,
//    val mobileNumber: String,
//    val address: String,
//
//    val dateOfBirth: String? = null,
//    val dateOfJoining: String? = null,
//    val dateOfLeaving: String? = null,
//    val retirementDate: String? = null,
//
//    val qualification: String? = null,
//    val researchPaper: String? = null,
//    val experience: String? = null,
//
//    val profileImagePath: String? = null
//)

@Serializable
data class UpdateEmployeeRequest(
    val employeeName: String,
    val fatherName: String,
    val gender: String,
    val email: String,
    val role: String,
    val designationId: String,
    val designationName: String,
    val scale: String,
    val departmentId: Long,
    val departmentName: String,
    val departmentType: String,
    val cnic: String,
    val mobileNumber: String,
    val address: String,
    val domicile: String,
    val dateOfBirth: String?,
    val dateOfJoining: String?,
    val dateOfLeaving: String?,
    val retirementDate: String?,
    val qualification: String?,
    val researchPaper: String?,
    val experience: String?,
    val employeeStatus: String,
    val profileImagePath: String? = null
)
