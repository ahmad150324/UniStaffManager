package com.fuuastisb.unistaffmanager.ui.auth.login

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*
import androidx.lifecycle.viewModelScope
import com.fuuastisb.unistaffmanager.data.model.auth.LoginRequest
import com.fuuastisb.unistaffmanager.data.remote.RetrofitClient
import kotlinx.coroutines.launch


class LoginViewModel : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onEmailChanged(value: String) {
//        uiState = uiState.copy(email = value, errorMessage = null)
        val emailError =
            if (value.isNotEmpty() && !Patterns.EMAIL_ADDRESS.matcher(value).matches())
                "Enter valid email"
            else
                null

        uiState = uiState.copy(
            email = value,
            emailError = emailError,
            generalError = null
        )
    }

    fun onPasswordChanged(value: String) {
        uiState = uiState.copy(password = value, generalError = null)
    }

    fun togglePasswordVisibility() {
        uiState = uiState.copy(isPasswordVisible = !uiState.isPasswordVisible)
    }

    fun login() {
        if (uiState.email.isBlank() && uiState.password.isBlank()) {
            uiState = uiState.copy(
                generalError = "Enter email and password"
            )
            return
        }

        if(uiState.emailError != null && uiState.password.isBlank()){
            uiState = uiState.copy(
                generalError = "Enter valid email and password"
            )
            return
        }

        if (uiState.email.isBlank()) {
            uiState = uiState.copy(
                generalError = "Enter email"
            )
            return
        }

        if (uiState.password.isBlank()) {
            uiState = uiState.copy(
                generalError = "Enter password"
            )
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(uiState.email).matches()) {
            uiState = uiState.copy(
                generalError = "Enter valid email"
            )
            return
        }


        viewModelScope.launch {
            try {
                val response = RetrofitClient.authApi.login(
                    LoginRequest(
                        email = uiState.email,
                        password = uiState.password
                    )
                )

                if (response.isSuccessful) {
                    val body = response.body()

                    if (body != null && body.success) {
                        uiState = uiState.copy(
                            role = body.role,
                            isLoggedIn = true,
                            loginSuccess = true,
                            generalError = null
                        )
                    } else {
                        uiState = uiState.copy(
                            generalError = body?.message ?: "Invalid credentials"
                        )
                    }

                } else {
                    //ERROR (401, 400, etc.)
                    uiState = uiState.copy(
                        generalError = "Invalid credentials"
                    )
                }

            } catch (e: Exception) {
                // real connection problems
                uiState = uiState.copy(
                    generalError = "Unable to connect to server"
                )
            }
        }

    }
}



