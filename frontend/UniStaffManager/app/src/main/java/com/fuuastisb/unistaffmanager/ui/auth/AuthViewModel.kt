package com.fuuastisb.unistaffmanager.ui.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {
    var email by mutableStateOf("")
        private set

    var role by mutableStateOf("")
        private set

    fun login(email: String, role: String) {
        this.email = email
        this.role = role
    }

    fun logout() {
        email = ""
        role = ""
    }
}
