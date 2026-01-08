package com.fuuastisb.unistaffmanager.ui.auth.forgotpassword

data class ForgotPasswordUiState(
    val email: String = "",
    val otp: String = "",

    val isEmailValid: Boolean = true,
    val emailError: String? = null,

    val showOtpField: Boolean = false,
    val otpSent: Boolean = false,

    val otpError: String? = null,

    val timerSeconds: Int = 0,
    val showResendOtp: Boolean = false,

    val infoMessage: String? = null,
    val navigateToReset: Boolean = false
)
