package com.fuuastisb.unistaffmanager.ui.auth.resetpassword

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import com.fuuastisb.unistaffmanager.data.model.auth.ResetPasswordRequest
import com.fuuastisb.unistaffmanager.data.remote.RetrofitClient
import com.fuuastisb.unistaffmanager.utils.ValidationUtils
import kotlinx.coroutines.launch

class ResetPasswordViewModel : ViewModel() {

    var uiState = mutableStateOf(ResetPasswordUiState())
        private set

    fun onNewPasswordChange(value: String) {
        uiState.value = uiState.value.copy(
            newPassword = value,
            passwordError = null
        )
    }


    fun onConfirmPasswordChange(value: String) {
        uiState.value = uiState.value.copy(
            confirmPassword = value,
            passwordError = null
        )
    }

    fun toggleNewPasswordVisibility() {
        uiState.value = uiState.value.copy(
            isNewPasswordVisible = !uiState.value.isNewPasswordVisible
        )
    }

    fun toggleConfirmPasswordVisibility() {
        uiState.value = uiState.value.copy(
            isConfirmPasswordVisible = !uiState.value.isConfirmPasswordVisible
        )
    }


//    fun resetPassword() {
//        val state = uiState.value
//
//        if (state.newPassword.isBlank() || state.confirmPassword.isBlank()) {
//            uiState.value = state.copy(
//                passwordError = "Enter both passwords"
//            )
//            return
//        }
//
//        if (state.newPassword != state.confirmPassword) {
//            uiState.value = state.copy(
//                passwordError = "Passwords do not match"
//            )
//            return
//        }
//
//        // UI-only success (backend later)
//        uiState.value = state.copy(
//            passwordError = null,
//            resetSuccess = true
//        )
//    }

    fun reset(email: String) {
        val state = uiState.value

        if (!ValidationUtils.isPasswordValid(state.newPassword)) {
            uiState.value = state.copy(passwordError = ValidationUtils.PASSWORD_ERROR)
            return
        }

        if (state.newPassword != state.confirmPassword) {
            uiState.value = state.copy(
                passwordError = "Passwords and Confirm Password do not match"
            )
            return
        }

        viewModelScope.launch {
            try {
                val response = RetrofitClient.authApi.resetPassword(
                    ResetPasswordRequest(email, state.newPassword)
                )

                if (response.isSuccessful) {
                    uiState.value = state.copy(resetSuccess = true)
                } else {
                    uiState.value = state.copy(
                        passwordError = "Reset failed"
                    )
                }

            } catch (e: Exception) {
                uiState.value = state.copy(
                    passwordError = "Unable to connect to server"
                )
            }
        }
    }
}
