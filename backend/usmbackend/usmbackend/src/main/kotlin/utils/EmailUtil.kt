package com.fuuastisb.utils

import jakarta.mail.*
import jakarta.mail.internet.*
import java.util.Properties

fun sendOtpEmail(toEmail: String, otp: String) {

    val props = Properties().apply {
        put("mail.smtp.host", "smtp.gmail.com")
        put("mail.smtp.port", "587")
        put("mail.smtp.auth", "true")
        put("mail.smtp.starttls.enable", "true")
    }

    val session = Session.getInstance(props, object : Authenticator() {
        override fun getPasswordAuthentication(): PasswordAuthentication {
            return PasswordAuthentication(
                "unistaffmanager@gmail.com",
                "zzytvhmvkmyaatfl"
            )
        }
    })

    val message = MimeMessage(session).apply {
        setFrom(InternetAddress("unistaffmanager@gmail.com"))
        setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail))
        subject = "UniStaff Manager - OTP"
        setText("Your OTP is $otp. Valid for 5 minutes.")
    }

    Transport.send(message)
}
