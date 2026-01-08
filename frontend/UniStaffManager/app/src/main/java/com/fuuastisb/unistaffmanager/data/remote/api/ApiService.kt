package com.fuuastisb.unistaffmanager.data.remote.api

import com.fuuastisb.unistaffmanager.data.model.auth.UserRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("/auth/login")
    suspend fun createUser(
        @Body user: UserRequest
    ): Response<Map<String, Int>>
}
