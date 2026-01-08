package com.fuuastisb.unistaffmanager.ui.auth.changepassword

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import com.fuuastisb.unistaffmanager.data.model.auth.ChangePasswordRequest
import com.fuuastisb.unistaffmanager.data.remote.BasicResponse
import com.fuuastisb.unistaffmanager.data.remote.RetrofitClient
import com.fuuastisb.unistaffmanager.utils.ValidationUtils
import kotlinx.coroutines.launch

class ChangePasswordViewModel : ViewModel() {

    var uiState = mutableStateOf(ChangePasswordUiState())
        private set

    fun onOldChange(v: String) {
        uiState.value = uiState.value.copy(oldPassword = v, error = null)
    }

    fun onNewChange(v: String) {
        uiState.value = uiState.value.copy(newPassword = v, error = null)
    }

    fun onConfirmChange(v: String) {
        uiState.value = uiState.value.copy(confirmPassword = v, error = null)
    }

    fun toggleOld() {
        uiState.value = uiState.value.copy(showOld = !uiState.value.showOld)
    }

    fun toggleNew() {
        uiState.value = uiState.value.copy(showNew = !uiState.value.showNew)
    }

    fun toggleConfirm() {
        uiState.value = uiState.value.copy(showConfirm = !uiState.value.showConfirm)
    }

    // ChangePasswordViewModel.kt

    fun submit(email: String) {
        val currentState = uiState.value

        // Validation
        if (currentState.oldPassword.isBlank() || currentState.newPassword.isBlank() || currentState.confirmPassword.isBlank()) {
            uiState.value = currentState.copy(error = "Complete all text fields")
            return
        }

        if (!ValidationUtils.isPasswordValid(currentState.newPassword)) {
            uiState.value = currentState.copy(error = ValidationUtils.PASSWORD_ERROR)
            return
        }

        if (currentState.newPassword != currentState.confirmPassword) {
            uiState.value = currentState.copy(error = "Passwords and Confirm Password not match")
            return
        }

        viewModelScope.launch {
            try {
                val response = RetrofitClient.authApi.changePassword(
                    ChangePasswordRequest(
                        email = email, // Ensure this is not empty
                        oldPassword = currentState.oldPassword,
                        newPassword = currentState.newPassword,
                        confirmPassword = currentState.confirmPassword
                    )
                )

                if (response.isSuccessful) {
                    // Must update .value directly for Compose to see the change
                    uiState.value = uiState.value.copy(success = true, error = null)
                } else {
                    // Parse the JSON error body into plain text
                    val rawError = response.errorBody()?.string() ?: ""
                    val message = try {
                        // Extract "message" field from JSON
                        com.google.gson.Gson().fromJson(rawError, BasicResponse::class.java).message
                    } catch (e: Exception) {
                        "User lookup failed"
                    }
                    uiState.value = uiState.value.copy(error = message)
                }
            } catch (e: Exception) {
                uiState.value = uiState.value.copy(error = "Connection Error: ${e.message}")
            }
        }
    }
}

