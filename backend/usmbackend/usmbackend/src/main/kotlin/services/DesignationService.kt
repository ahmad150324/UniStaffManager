package com.fuuastisb.services

import com.fuuastisb.db.tables.DesignationsTable
import com.fuuastisb.models.request.CreateDesignationRequest
import com.fuuastisb.models.request.UpdateDesignationRequest
import com.fuuastisb.models.response.DesignationResponse
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction
import org.postgresql.util.PSQLException

class DesignationService {

    fun getAllDesignations(): List<DesignationResponse> = transaction {
        DesignationsTable.selectAll().map {
            DesignationResponse(
                designationId = it[DesignationsTable.designationid],
                designationName = it[DesignationsTable.designationname],
                scale = it[DesignationsTable.scale],
                status = it[DesignationsTable.status]
            )
        }
    }

    private fun validateDesignation(name: String, scale: String) {
        val scaleInt = scale.toIntOrNull()
            ?: throw IllegalArgumentException("Scale must be a valid number")

        if (scaleInt !in 1..22) {
            throw IllegalArgumentException("Scale must be between 1 and 22")
        }

        if (name.isBlank()) {
            throw IllegalArgumentException("Designation name cannot be empty")
        }
    }

    fun createDesignation(request: CreateDesignationRequest) {
        validateDesignation(request.designationName, request.scale)
        transaction {
            try {
                DesignationsTable.insert {
                    it[designationid] = request.designationId.trim()
                    it[designationname] = request.designationName.trim()
                    it[scale] = request.scale
                    it[status] = "Active"
                }
            } catch (e: Exception) {
                val cause = e.cause
                if (e.message?.contains("23505") == true || (cause is PSQLException && cause.sqlState == "23505")) {
                    throw IllegalArgumentException("Designation ID or Name already exists")
                }
                throw e
            }
        }
    }

    fun updateDesignation(id: String, request: UpdateDesignationRequest) {
        validateDesignation(request.designationName, request.scale)
        transaction {
            try {
                DesignationsTable.update({ DesignationsTable.designationid eq id }) {
                    it[designationname] = request.designationName.trim()
                    it[scale] = request.scale
                    it[status] = request.status
                }
            } catch (e: Exception) {
                val cause = e.cause
                if (e.message?.contains("23505") == true || (cause is PSQLException && cause.sqlState == "23505")) {
                    throw IllegalArgumentException("Another designation with this name already exists")
                }
                throw e
            }
        }
    }

    fun deleteDesignation(id: String) = transaction {
        DesignationsTable.deleteWhere { DesignationsTable.designationid eq id }
    }
}