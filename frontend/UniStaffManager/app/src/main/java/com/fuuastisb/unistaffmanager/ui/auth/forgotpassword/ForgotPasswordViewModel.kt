package com.fuuastisb.unistaffmanager.ui.auth.forgotpassword

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fuuastisb.unistaffmanager.data.model.auth.ForgotPasswordRequest
import com.fuuastisb.unistaffmanager.data.model.auth.VerifyOtpRequest
import com.fuuastisb.unistaffmanager.data.remote.RetrofitClient
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ForgotPasswordViewModel : ViewModel() {

    var uiState = androidx.compose.runtime.mutableStateOf(ForgotPasswordUiState())
        private set

    fun onEmailChange(value: String) {
        uiState.value = uiState.value.copy(
            email = value,
            isEmailValid = true,
            emailError = null,
            infoMessage = null
        )
    }

    fun onOtpChange(value: String) {
        uiState.value = uiState.value.copy(
            otp = value,
            otpError = null
        )
    }

    fun sendOtp() {
        val email = uiState.value.email

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            uiState.value = uiState.value.copy(
                isEmailValid = false,
                emailError = "Enter valid email"
            )
            return
        }

        viewModelScope.launch {
            try {
                val response = RetrofitClient.authApi.forgotPassword(
                    ForgotPasswordRequest(email)
                )

                if (response.isSuccessful) {
                    uiState.value = uiState.value.copy(
                        otpSent = true,
                        showOtpField = true,
                        infoMessage = "OTP sent to email",
                        timerSeconds = 60,
                        showResendOtp = false
                    )
                    startTimer()
                } else {
                    uiState.value = uiState.value.copy(
                        isEmailValid = false,
                        emailError = "Email not registered"
                    )
                }
            } catch (e: Exception) {
                uiState.value = uiState.value.copy(
                    emailError = "Unable to connect to server"
                )
            }
        }
    }

    fun confirmOtp() {
        val state = uiState.value

        if (state.otp.length != 6) {
            uiState.value = state.copy(
                otpError = "Enter valid OTP"
            )
            return
        }

        viewModelScope.launch {
            try {
                val response = RetrofitClient.authApi.verifyOtp(
                    VerifyOtpRequest(state.email, state.otp)
                )

                if (response.isSuccessful) {
                    uiState.value = state.copy(
                        navigateToReset = true
                    )
                } else {
                    uiState.value = state.copy(
                        otpError = "Invalid or expired OTP"
                    )
                }
            } catch (e: Exception) {
                uiState.value = state.copy(
                    otpError = "Server error"
                )
            }
        }
    }

    fun resendOtp() {
        sendOtp()
    }

    private fun startTimer() {
        viewModelScope.launch {
            for (i in 60 downTo 1) {
                delay(1000)
                uiState.value = uiState.value.copy(timerSeconds = i)
            }
            uiState.value = uiState.value.copy(showResendOtp = true)
        }
    }
}
