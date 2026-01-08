package com.fuuastisb.services

import com.fuuastisb.db.tables.DepartmentsTable
import com.fuuastisb.models.request.CreateDepartmentRequest
import com.fuuastisb.models.request.UpdateDepartmentRequest
import com.fuuastisb.models.response.DepartmentResponse
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction
import org.postgresql.util.PSQLException
import java.time.LocalDateTime

class DepartmentService {

    fun getAllDepartments(): List<DepartmentResponse> =
        transaction {
            DepartmentsTable.selectAll().map {
                DepartmentResponse(
                    departmentId = it[DepartmentsTable.departmentId], // Long
                    departmentName = it[DepartmentsTable.departmentName],
                    departmentType = it[DepartmentsTable.departmentType],
                    status = it[DepartmentsTable.status],
                    createdAt = it[DepartmentsTable.createdAt]
                )
            }
        }

    fun createDepartment(request: CreateDepartmentRequest) {
        transaction {
            try {
                DepartmentsTable.insert {
                    it[departmentName] = request.departmentName.trim()
                    it[departmentType] = request.departmentType
                    it[status] = "Active"
                    it[createdAt] = LocalDateTime.now()
                }
            } catch (e: Exception) {
                val cause = e.cause
                if (e.message?.contains("23505") == true ||
                    (cause is PSQLException && cause.sqlState == "23505")
                ) {
                    throw IllegalArgumentException("Department already exists")
                }
                throw e
            }
        }
    }

    fun updateDepartment(id: Long, request: UpdateDepartmentRequest) {
        try {
            transaction {
                DepartmentsTable.update({ DepartmentsTable.departmentId eq id }) {
                    it[departmentName] = request.departmentName.trim()
                    it[departmentType] = request.departmentType
                    it[status] = request.status
                }
            }
        } catch (e: Exception) {
            val cause = e.cause
            if (e.message?.contains("23505") == true ||
                (cause is PSQLException && cause.sqlState == "23505")
            ) {
                throw IllegalArgumentException("A department with this name already exists")
            }
            throw e
        }
    }

    fun deleteDepartment(id: Long) =
        transaction {
            DepartmentsTable.deleteWhere {
                DepartmentsTable.departmentId eq id
            }
        }
}
