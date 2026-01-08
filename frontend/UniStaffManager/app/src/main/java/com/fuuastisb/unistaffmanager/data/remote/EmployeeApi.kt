//package com.fuuastisb.unistaffmanager.data.remote
//
//import com.fuuastisb.unistaffmanager.data.model.employee.CreateEmployeeRequest
//import com.fuuastisb.unistaffmanager.data.model.employee.EmployeeUiModel
//import com.fuuastisb.unistaffmanager.data.model.employee.UpdateEmployeeRequest
//import okhttp3.MultipartBody
//import okhttp3.RequestBody
//import okhttp3.Response
//import retrofit2.http.*
//
//interface EmployeeApi {
//
//    @GET("employees")
//    suspend fun getEmployees(
//        @Query("search") search: String? = null
//    ): List<EmployeeUiModel>
//
////    @POST("employees")
////    suspend fun createEmployee(
////        @Body request: CreateEmployeeRequest
////    )
//    @Multipart
//    @POST("employees")
//    suspend fun createEmployee(
//        @Part("employee") employeeJson: RequestBody,
//        @Part profileImage: MultipartBody.Part?
//    ): Response<ApiResponse>
//
//    @PUT("employees/{employeeId}")
//    suspend fun updateEmployee(
//        @Path("employeeId") employeeId: String,
//        @Body request: UpdateEmployeeRequest
//    )
//
//    @DELETE("employees/{employeeId}")
//    suspend fun deleteEmployee(
//        @Path("employeeId") employeeId: String
//    )
//}

package com.fuuastisb.unistaffmanager.data.remote

//import com.fuuastisb.unistaffmanager.data.model.employee.CreateEmployeeRequest
//import retrofit2.Response
//import retrofit2.http.*
//
//interface EmployeeApi {
//
//    @POST("employees")
//    suspend fun createEmployee(
//        @Body request: CreateEmployeeRequest
//    ): Response<Unit>
//
//    @PUT("employees/{id}")
//    suspend fun updateEmployee(
//        @Path("id") employeeId: Long,
//        @Body request: CreateEmployeeRequest
//    ): Response<Unit>
//
//    @GET("employees")
//    suspend fun getEmployees(): Response<List<Map<String, Any>>>
//
//    @DELETE("employees/{id}")
//    suspend fun deleteEmployee(
//        @Path("id") employeeId: Long
//    ): Response<Unit>
//}


import com.fuuastisb.unistaffmanager.data.model.employee.CreateEmployeeRequest
import com.fuuastisb.unistaffmanager.data.model.employee.UpdateEmployeeRequest
import com.fuuastisb.unistaffmanager.data.model.employee.Employee
import retrofit2.Response
import retrofit2.http.*

interface EmployeeApi {

    @GET("employees")
    suspend fun getEmployees(
        @Query("search") search: String? = null
    ): List<Employee>

    @POST("employees")
    suspend fun createEmployee(
        @Body request: CreateEmployeeRequest
    ): Response<Unit>

    @PUT("employees/{id}")
    suspend fun updateEmployee(
        @Path("id") employeeId: String,
        @Body request: UpdateEmployeeRequest
    ): Response<Unit>

    @DELETE("employees/{id}")
    suspend fun deleteEmployee(
        @Path("id") employeeId: String
    ): Response<Unit>
}

