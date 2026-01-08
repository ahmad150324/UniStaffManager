package com.fuuastisb.unistaffmanager.ui.auth.changepassword

data class ChangePasswordUiState(
    val oldPassword: String = "",
    val newPassword: String = "",
    val confirmPassword: String = "",

    val showOld: Boolean = false,
    val showNew: Boolean = false,
    val showConfirm: Boolean = false,

    val error: String? = null,
    val success: Boolean = false
)


