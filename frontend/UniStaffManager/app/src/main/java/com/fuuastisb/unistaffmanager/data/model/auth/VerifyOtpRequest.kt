package com.fuuastisb.unistaffmanager.data.model.auth

data class VerifyOtpRequest(
    val email: String,
    val otp: String
)