//package com.fuuastisb.unistaffmanager.data.remote
//
//import com.fuuastisb.unistaffmanager.data.model.employee.CreateEmployeeRequest
//import com.fuuastisb.unistaffmanager.data.model.employee.UpdateEmployeeRequest
//import com.fuuastisb.unistaffmanager.data.model.employee.Employee
//import retrofit2.Response
//import retrofit2.http.*
//
//interface EmployeeApi {
//
//    @GET("employees")
//    suspend fun getEmployees(
//        @Query("search") search: String? = null
//    ): List<Employee>
//
//    @POST("employees")
//    suspend fun createEmployee(
//        @Body request: CreateEmployeeRequest
//    ): Response<Unit>
//
//    @PUT("employees/{id}")
//    suspend fun updateEmployee(
//        @Path("id") employeeId: String,
//        @Body request: UpdateEmployeeRequest
//    ): Response<Unit>
//
//    @DELETE("employees/{id}")
//    suspend fun deleteEmployee(
//        @Path("id") employeeId: String
//    ): Response<Unit>
//}

package com.fuuastisb.unistaffmanager.data.remote

import com.fuuastisb.unistaffmanager.data.model.employee.Employee
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface EmployeeApi {

    /* ================= GET ================= */

    @GET("employees")
    suspend fun getEmployees(
        @Query("search") search: String? = null
    ): List<Employee>

    /* ================= CREATE (MULTIPART) ================= */

    @Multipart
    @POST("employees")
    suspend fun createEmployeeMultipart(

        @Part("employeeId") employeeId: RequestBody,
        @Part("employeeName") employeeName: RequestBody,
        @Part("fatherName") fatherName: RequestBody,
        @Part("gender") gender: RequestBody,
        @Part("email") email: RequestBody,
        @Part("password") password: RequestBody,
        @Part("role") role: RequestBody,

        @Part("designationId") designationId: RequestBody,
        @Part("designationName") designationName: RequestBody,
        @Part("scale") scale: RequestBody,

        @Part("departmentId") departmentId: RequestBody,
        @Part("departmentName") departmentName: RequestBody,
        @Part("departmentType") departmentType: RequestBody,

        @Part("domicile") domicile: RequestBody,
        @Part("cnic") cnic: RequestBody,
        @Part("mobileNumber") mobileNumber: RequestBody,
        @Part("address") address: RequestBody,

        @Part("dateOfBirth") dateOfBirth: RequestBody?,
        @Part("dateOfJoining") dateOfJoining: RequestBody?,
        @Part("dateOfLeaving") dateOfLeaving: RequestBody?,
        @Part("retirementDate") retirementDate: RequestBody?,

        @Part("qualification") qualification: RequestBody?,
        @Part("researchPaper") researchPaper: RequestBody?,
        @Part("experience") experience: RequestBody?,

        @Part("employeeStatus") employeeStatus: RequestBody,

        @Part profileImage: MultipartBody.Part?   // 🔥 FILE
    ): Response<Unit>

    /* ================= UPDATE (MULTIPART) ================= */

    @Multipart
    @PUT("employees/{id}")
    suspend fun updateEmployeeMultipart(
        @Path("id") employeeId: String,

        @Part("employeeName") employeeName: RequestBody,
        @Part("fatherName") fatherName: RequestBody,
        @Part("gender") gender: RequestBody,
        @Part("email") email: RequestBody,
        @Part("role") role: RequestBody,

        @Part("designationId") designationId: RequestBody,
        @Part("designationName") designationName: RequestBody,
        @Part("scale") scale: RequestBody,

        @Part("departmentId") departmentId: RequestBody,
        @Part("departmentName") departmentName: RequestBody,
        @Part("departmentType") departmentType: RequestBody,

        @Part("domicile") domicile: RequestBody,
        @Part("cnic") cnic: RequestBody,
        @Part("mobileNumber") mobileNumber: RequestBody,
        @Part("address") address: RequestBody,

        @Part("dateOfBirth") dateOfBirth: RequestBody?,
        @Part("dateOfJoining") dateOfJoining: RequestBody?,
        @Part("dateOfLeaving") dateOfLeaving: RequestBody?,
        @Part("retirementDate") retirementDate: RequestBody?,

        @Part("qualification") qualification: RequestBody?,
        @Part("researchPaper") researchPaper: RequestBody?,
        @Part("experience") experience: RequestBody?,

        @Part("employeeStatus") employeeStatus: RequestBody,

        @Part profileImage: MultipartBody.Part?   // 🔥 FILE
    ): Response<Unit>

    /* ================= DELETE ================= */

    @DELETE("employees/{id}")
    suspend fun deleteEmployee(
        @Path("id") employeeId: String
    ): Response<Unit>
}
