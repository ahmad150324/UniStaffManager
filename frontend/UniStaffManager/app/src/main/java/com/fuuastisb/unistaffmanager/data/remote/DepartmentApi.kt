package com.fuuastisb.unistaffmanager.data.remote

import com.fuuastisb.unistaffmanager.data.model.department.*
import retrofit2.Response
import retrofit2.http.*

interface DepartmentApi {

    @GET("departments")
    suspend fun getDepartments(): Response<List<Department>>

    @POST("departments")
    suspend fun createDepartment(
        @Body request: CreateDepartmentRequest
    ): Response<Unit>

    @PUT("departments/{id}")
    suspend fun updateDepartment(
        @Path("id") id: Int,
        @Body request: UpdateDepartmentRequest
    ): Response<Unit>

    @DELETE("departments/{id}")
    suspend fun deleteDepartment(
        @Path("id") id: Int
    ): Response<Unit>
}
