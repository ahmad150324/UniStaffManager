package com.fuuastisb.unistaffmanager.utils

object ValidationUtils {
    fun isPasswordValid(password: String): Boolean {
        val regex = Regex(
            pattern = "^" +
                    "(?=.*[a-z])" +        // at least 1 lowercase
                    "(?=.*[A-Z])" +        // at least 1 uppercase
                    "(?=.*\\d)" +          // at least 1 digit
                    "(?=.*[@#\$%^&+=!])" + // at least 1 symbol
                    ".{6,}" +               // min length 6
                    "$"
        )
        return regex.matches(password)
    }

    const val PASSWORD_ERROR = "Password must be 6+ characters with Uppercase, Lowercase, Number, and Symbol (@#\$%^&+=!)."

    fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

}