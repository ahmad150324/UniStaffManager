package com.fuuastisb.utils

import org.mindrot.jbcrypt.BCrypt

object PasswordUtils {

    // 🔐 PASSWORD VALIDATION
    fun isValid(password: String): Boolean {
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

    // 🔐 HASH PASSWORD
    fun hash(password: String): String {
        return BCrypt.hashpw(password, BCrypt.gensalt())
    }

    // 🔐 VERIFY PASSWORD
    fun verify(password: String, hashedPassword: String): Boolean {
        return BCrypt.checkpw(password, hashedPassword)
    }
}
