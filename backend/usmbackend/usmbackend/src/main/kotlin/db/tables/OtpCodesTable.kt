package com.fuuastisb.db.tables

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.datetime

object OtpCodesTable : Table("otp_codes") {
    val email = varchar("email", 255)
    val otp = varchar("otp", 6)
    val createdAt = datetime("created_at")
}

