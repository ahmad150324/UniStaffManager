package com.fuuastisb.models.response

import kotlinx.serialization.Contextual
import java.time.LocalDateTime

@kotlinx.serialization.Serializable
data class DepartmentResponse(
    val departmentId: Long,
    val departmentName: String,
    val departmentType: String,
    val status: String,
    @Contextual val createdAt: LocalDateTime
)
