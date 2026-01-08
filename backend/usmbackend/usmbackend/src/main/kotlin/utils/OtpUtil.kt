package com.fuuastisb.utils

fun generateOtp(): String {
    return (100000..999999).random().toString()
}
