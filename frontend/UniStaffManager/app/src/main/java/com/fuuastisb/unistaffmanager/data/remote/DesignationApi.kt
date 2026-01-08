package com.fuuastisb.unistaffmanager.data.remote

import com.fuuastisb.unistaffmanager.data.model.designation.*
import retrofit2.Response
import retrofit2.http.*

interface DesignationApi {
    @GET("designations")
    suspend fun getDesignations(): Response<List<Designation>>

    @POST("designations")
    suspend fun createDesignation(@Body request: CreateDesignationRequest): Response<Unit>

    @PUT("designations/{id}")
    suspend fun updateDesignation(@Path("id") id: String, @Body request: UpdateDesignationRequest): Response<Unit>

    @DELETE("designations/{id}")
    suspend fun deleteDesignation(@Path("id") id: String): Response<Unit>
}