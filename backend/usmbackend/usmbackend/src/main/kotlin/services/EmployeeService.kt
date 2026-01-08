package com.fuuastisb.services

import com.fuuastisb.db.tables.*
import com.fuuastisb.models.request.CreateEmployeeRequest
import com.fuuastisb.models.request.UpdateEmployeeRequest
import com.fuuastisb.models.response.EmployeeResponse
import com.fuuastisb.utils.PasswordUtils
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.time.LocalDate

class EmployeeService {

    /* ================= CREATE ================= */

    fun createEmployee(req: CreateEmployeeRequest) = transaction {

        if (!PasswordUtils.isValid(req.password))
            throw IllegalArgumentException("Password does not meet security requirements")


        if (
            UsersTable
                .selectAll()
                .where { UsersTable.email eq req.email }
                .any()
        )throw IllegalArgumentException("Email already registered")



        if (
            EmployeesTable
                .selectAll()
                .where { EmployeesTable.cnic eq req.cnic }
                .any()
        ) throw IllegalArgumentException("CNIC already exists")


        if (
            EmployeesTable
                .selectAll()
                .where { EmployeesTable.employeeid eq req.employeeId }
                .any()
        ) throw IllegalArgumentException("Employee ID already exists")

        validateRoleRules(
            role = req.role,
            departmentType = req.departmentType,
            departmentId = req.departmentId,
            currentEmployeeId = null
        )

        EmployeesTable.insert {
            it[employeeid] = req.employeeId
            it[employeename] = req.employeeName
            it[fathername] = req.fatherName
            it[gender] = req.gender
            it[designationid] = req.designationId
            it[designationname] = req.designationName
            it[departmenttype] = req.departmentType
            it[departmentname] = req.departmentName
            it[domicile] = req.domicile
            it[cnic] = req.cnic
            it[dateofbirth] = req.dateOfBirth?.let(LocalDate::parse)
            it[dateofjoining] = req.dateOfJoining?.let(LocalDate::parse)
            it[dateofleaving] = req.dateOfLeaving?.let(LocalDate::parse)
            it[retirementdate] = req.retirementDate?.let(LocalDate::parse)
            it[qualification] = req.qualification
            it[researchpaper] = req.researchPaper
            it[experience] = req.experience
            it[mobilenumber] = req.mobileNumber
            it[address] = req.address
            it[departmentid] = req.departmentId
            it[role] = req.role
            it[employeeStatus] = req.employeeStatus
            it[status] = "Active"
        }

        UsersTable.insert {
            it[email] = req.email
            it[password] = PasswordUtils.hash(req.password)
            it[role] = req.role
            it[employeeid] = req.employeeId
            it[isfirstlogin] = true
        }

        DesignationHistoryTable.insert {
            it[employeeid] = req.employeeId
            it[designationid] = req.designationId
            it[scale] = req.scale
            it[promotiondate] = LocalDate.now()
            it[iscurrent] = true
        }
    }

    /* ================= UPDATE ================= */

    fun updateEmployee(id: String, req: UpdateEmployeeRequest) = transaction {

        val existingEmployee =
            EmployeesTable
                .selectAll()
                .where { EmployeesTable.employeeid eq id }
                .singleOrNull()
                ?: throw IllegalArgumentException("Employee not found")


        if (
            UsersTable
                .selectAll()
                .where {
                    (UsersTable.email eq req.email) and
                            (UsersTable.employeeid neq id)
                }
                .any()
        ) throw IllegalArgumentException("Email already registered")


        if (
            EmployeesTable
                .selectAll()
                .where {
                    (EmployeesTable.cnic eq req.cnic) and
                            (EmployeesTable.employeeid neq id)
                }
                .any()
        ) error("CNIC already exists")

        validateRoleRules(
            role = req.role,
            departmentType = req.departmentType,
            departmentId = req.departmentId,
            currentEmployeeId = id
        )

        EmployeesTable.update({ EmployeesTable.employeeid eq id }) {
            it[employeename] = req.employeeName
            it[fathername] = req.fatherName
            it[gender] = req.gender
            it[designationid] = req.designationId
            it[designationname] = req.designationName
            it[departmenttype] = req.departmentType
            it[departmentname] = req.departmentName
            it[domicile] = req.domicile
            it[cnic] = req.cnic
            it[dateofbirth] = req.dateOfBirth?.let(LocalDate::parse)
            it[dateofjoining] = req.dateOfJoining?.let(LocalDate::parse)
            it[dateofleaving] = req.dateOfLeaving?.let(LocalDate::parse)
            it[retirementdate] = req.retirementDate?.let(LocalDate::parse)
            it[qualification] = req.qualification
            it[researchpaper] = req.researchPaper
            it[experience] = req.experience
            it[mobilenumber] = req.mobileNumber
            it[address] = req.address
            it[departmentid] = req.departmentId
            it[role] = req.role
            it[employeeStatus] = req.employeeStatus
            it[status] = "Active"
        }

        UsersTable.update({ UsersTable.employeeid eq id }) {
            it[email] = req.email
            it[role] = req.role
        }

        if (existingEmployee[EmployeesTable.designationid] != req.designationId) {

            DesignationHistoryTable.update({
                (DesignationHistoryTable.employeeid eq id) and
                        (DesignationHistoryTable.iscurrent eq true)
            }) {
                it[iscurrent] = false
            }

            DesignationHistoryTable.insert {
                it[employeeid] = id
                it[designationid] = req.designationId
                it[scale] = req.scale
                it[promotiondate] = LocalDate.now()
                it[iscurrent] = true
            }
        }
    }

    /* ================= DELETE ================= */

    fun deleteEmployee(id: String) = transaction {
        DesignationHistoryTable.deleteWhere { employeeid eq id }
        UsersTable.deleteWhere { employeeid eq id }
        EmployeesTable.deleteWhere { employeeid eq id }
    }

    /* ================= GET / SEARCH ================= */

    fun getEmployees(search: String?): List<EmployeeResponse> = transaction {

        val query =
            if (search.isNullOrBlank()) {
                EmployeesTable.selectAll()
            } else {
                EmployeesTable
                    .selectAll()
                    .where {
                        (EmployeesTable.employeeid like "%$search%") or
                                (EmployeesTable.employeename like "%$search%") or
                                (EmployeesTable.departmentname like "%$search%")
                    }
            }

        query.map {
            EmployeeResponse(
                employeeId = it[EmployeesTable.employeeid],
                employeeName = it[EmployeesTable.employeename],
                departmentName = it[EmployeesTable.departmentname],
                designationName = it[EmployeesTable.designationname],
                role = it[EmployeesTable.role],
                employeeStatus = it[EmployeesTable.employeeStatus]
            )
        }
    }

    /* ================= ROLE VALIDATIONS ================= */

    private fun validateRoleRules(
        role: String,
        departmentType: String,
        departmentId: Long,
        currentEmployeeId: String?
    ) {

        // VC / IC / Registrar (only one in university)
        if (role in listOf("VC", "IC", "Registrar")) {
            val exists =
                EmployeesTable
                    .selectAll()
                    .where {
                        (EmployeesTable.role eq role) and
                                (currentEmployeeId?.let {
                                    EmployeesTable.employeeid neq it
                                } ?: Op.TRUE)
                    }
                    .any()

            if (exists) throw IllegalArgumentException("$role already exists in university")
        }

        // HOD (one per academic department)
        if (role == "HOD") {
            if (departmentType != "Academic")
                throw IllegalArgumentException("HOD must belong to Academic department")


            val exists =
                EmployeesTable
                    .selectAll()
                    .where {
                        (EmployeesTable.role eq "HOD") and
                                (EmployeesTable.departmentid eq departmentId) and
                                (currentEmployeeId?.let {
                                    EmployeesTable.employeeid neq it
                                } ?: Op.TRUE)
                    }
                    .any()

            if (exists) throw IllegalArgumentException("HOD for this department already exists")

        }

        // Directors (one per admin department)
        if (role.startsWith("Director")) {
            if (departmentType != "Administrative")
                throw IllegalArgumentException("Director must belong to Administrative department")


            val exists =
                EmployeesTable
                    .selectAll()
                    .where {
                        (EmployeesTable.role eq role) and
                                (EmployeesTable.departmentid eq departmentId) and
                                (currentEmployeeId?.let {
                                    EmployeesTable.employeeid neq it
                                } ?: Op.TRUE)
                    }
                    .any()

            if (exists)throw IllegalArgumentException("$role for this department already exists")
        }
    }
}
