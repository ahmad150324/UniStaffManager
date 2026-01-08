package com.fuuastisb.unistaffmanager.data.remote

import com.fuuastisb.unistaffmanager.data.model.auth.ChangePasswordRequest
import com.fuuastisb.unistaffmanager.data.model.auth.ForgotPasswordRequest
import com.fuuastisb.unistaffmanager.data.model.auth.LoginRequest
import com.fuuastisb.unistaffmanager.data.model.auth.LoginResponse
import com.fuuastisb.unistaffmanager.data.model.auth.ResetPasswordRequest
import com.fuuastisb.unistaffmanager.data.model.auth.VerifyOtpRequest


import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

data class BasicResponse(
    val success: Boolean,
    val message: String
)
interface AuthApi {

    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>


    @POST("forgot-password")
    suspend fun forgotPassword(
        @Body request: ForgotPasswordRequest
    ): Response<Map<String, String>>

    @POST("verify-otp")
    suspend fun verifyOtp(
        @Body request: VerifyOtpRequest
    ): Response<Map<String, String>>

    @POST("reset-password")
    suspend fun resetPassword(
        @Body request: ResetPasswordRequest
    ): Response<Map<String, String>>

    @POST("change-password")
    suspend fun changePassword(
        @Body request: ChangePasswordRequest
    ): Response<BasicResponse>

}
