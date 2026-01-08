package com.fuuastisb.unistaffmanager.ui.auth.login

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val loading: Boolean = false,
    val emailError: String? = null,
    val generalError: String? = null,
    val role: String? = null,
    val isLoggedIn: Boolean = false,
    val error: String? = null,
    val loginSuccess: Boolean = false
)
