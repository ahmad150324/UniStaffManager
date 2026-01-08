package com.fuuastisb.unistaffmanager.data.model.employee

//import kotlinx.serialization.Serializable
//
//@Serializable
//data class EmployeeUiModel(
//    val employeeId: String,
//    val employeeName: String,
//    val departmentName: String,
//    val designationName: String,
//    val role: String,
//    val employeeStatus: String,
//    val profileImagePath: String? = null
//)

import kotlinx.serialization.Serializable

@Serializable
data class Employee(
    val employeeId: String?,  // Can be null from API
    val employeeName: String?,  // Can be null from API
    val fatherName: String?,  // Can be null from API
    val gender: String?,  // Can be null from API
    val email: String?,  // Can be null from API - THIS WAS THE ERROR!
    val role: String?,  // Can be null from API
    val designationId: String?,  // Can be null from API
    val designationName: String?,  // Can be null from API
    val scale: String?,  // Can be null from API
    val departmentId: Long?,  // Can be null from API
    val departmentName: String?,  // Can be null from API
    val departmentType: String?,  // Can be null from API
    val cnic: String?,  // Can be null from API
    val mobileNumber: String?,  // Can be null from API
    val address: String?,  // Can be null from API
    val domicile: String?,  // Can be null from API
    val dateOfBirth: String?,
    val dateOfJoining: String?,
    val dateOfLeaving: String?,
    val retirementDate: String?,
    val qualification: String?,
    val researchPaper: String?,
    val experience: String?,
    val employeeStatus: String?,  // Can be null from API
    val profileImagePath: String? = null
)
