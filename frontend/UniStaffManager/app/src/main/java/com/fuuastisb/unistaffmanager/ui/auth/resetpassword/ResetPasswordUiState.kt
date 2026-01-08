package com.fuuastisb.unistaffmanager.ui.auth.resetpassword

data class ResetPasswordUiState(
    val newPassword: String = "",
    val confirmPassword: String = "",

    var passwordError: String? = "",
    var resetSuccess: Boolean = false,
    val isNewPasswordVisible: Boolean = false,
    val isConfirmPasswordVisible: Boolean = false
)
