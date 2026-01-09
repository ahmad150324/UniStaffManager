package com.fuuastisb.services

import com.fuuastisb.db.tables.*
import com.fuuastisb.models.request.CreateEmployeeRequest
import com.fuuastisb.models.request.UpdateEmployeeRequest
import com.fuuastisb.models.response.EmployeeResponse
import com.fuuastisb.utils.PasswordUtils
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction
import java.io.File
import java.time.LocalDate
import java.util.*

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

        validateEmployeeDates(
            dateOfBirth = req.dateOfBirth,
            dateOfJoining = req.dateOfJoining,
            dateOfLeaving = req.dateOfLeaving,
            retirementDate = req.retirementDate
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

    /* =========================================================
   MULTIPART WRAPPERS (NEW – SAFE)
   ========================================================= */

//    fun createEmployeeMultipart(
//        formData: Map<String, String>,
//        imageBytes: ByteArray?,
//        imageName: String?
//    ) {
//
////        val imagePath = imageBytes?.let {
////            saveProfileImage(
////                employeeId = formData["employeeId"]!!,
////                originalName = imageName!!,
////                bytes = it
////            )
////        }
//        val imagePath = if (imageBytes != null) {
//            if (imageName.isNullOrBlank())
//                throw IllegalArgumentException("Image name missing")
//
//            saveProfileImage(
////                employeeId = formData["employeeId"]!!,
////                originalName = imageName,
////                bytes = imageBytes
//                employeeId = formData["employeeId"]!!,
//                bytes = imageBytes,
//                contentType = imageContentType
//            )
//        } else null
//
//
//        val request = CreateEmployeeRequest(
//            employeeId = formData["employeeId"]!!,
//            employeeName = formData["employeeName"]!!,
//            fatherName = formData["fatherName"]!!,
//            gender = formData["gender"]!!,
//
//            email = formData["email"]!!,
//            password = formData["password"]!!,
//            role = formData["role"]!!,
//
//            designationId = formData["designationId"]!!,
//            designationName = formData["designationName"]!!,
//            scale = formData["scale"]!!,
//
//            departmentId = formData["departmentId"]!!.toLong(),
//            departmentType = formData["departmentType"]!!,
//            departmentName = formData["departmentName"]!!,
//
//            cnic = formData["cnic"]!!,
//            mobileNumber = formData["mobileNumber"]!!,
//            address = formData["address"]!!,
//            domicile = formData["domicile"]!!,
//
//            dateOfBirth = formData["dateOfBirth"],
//            dateOfJoining = formData["dateOfJoining"],
//            dateOfLeaving = formData["dateOfLeaving"],
//            retirementDate = formData["retirementDate"],
//
//            qualification = formData["qualification"],
//            researchPaper = formData["researchPaper"],
//            experience = formData["experience"],
//
//            employeeStatus = formData["employeeStatus"]!!
//        )
//
//        /* 🔥 CALL OLD FUNCTION (UNCHANGED) */
//        createEmployee(request)
//
//        /* 🔥 Save image path AFTER employee exists */
//        imagePath?.let {
//            updateProfileImagePath(request.employeeId, it)
//        }
//    }

    fun createEmployeeMultipart(
        formData: Map<String, String>,
        imageBytes: ByteArray?,
        imageContentType: String?
    ) {

        val imagePath =
            if (imageBytes != null) {
                saveProfileImage(
                    employeeId = formData["employeeId"]!!,
                    bytes = imageBytes,
                    contentType = imageContentType
                )
            } else null

        val request = CreateEmployeeRequest(
            employeeId = formData["employeeId"]!!,
            employeeName = formData["employeeName"]!!,
            fatherName = formData["fatherName"]!!,
            gender = formData["gender"]!!,

            email = formData["email"]!!,
            password = formData["password"]!!,
            role = formData["role"]!!,

            designationId = formData["designationId"]!!,
            designationName = formData["designationName"]!!,
            scale = formData["scale"]!!,

            departmentId = formData["departmentId"]!!.toLong(),
            departmentType = formData["departmentType"]!!,
            departmentName = formData["departmentName"]!!,

            cnic = formData["cnic"]!!,
            mobileNumber = formData["mobileNumber"]!!,
            address = formData["address"]!!,
            domicile = formData["domicile"]!!,

            dateOfBirth = formData["dateOfBirth"],
            dateOfJoining = formData["dateOfJoining"],
            dateOfLeaving = formData["dateOfLeaving"],
            retirementDate = formData["retirementDate"],

            qualification = formData["qualification"],
            researchPaper = formData["researchPaper"],
            experience = formData["experience"],

            employeeStatus = formData["employeeStatus"]!!
        )

        createEmployee(request)

        if (imagePath != null) {
            updateProfileImagePath(request.employeeId, imagePath)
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

        validateEmployeeDates(
            dateOfBirth = req.dateOfBirth,
            dateOfJoining = req.dateOfJoining,
            dateOfLeaving = req.dateOfLeaving,
            retirementDate = req.retirementDate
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

//    fun updateEmployeeMultipart(
//        employeeId: String,
//        formData: Map<String, String>,
//        imageBytes: ByteArray?,
//        imageName: String?
//    ) {
//
////        val imagePath = imageBytes?.let {
////            saveProfileImage(employeeId, imageName!!, it)
////        }
//        val imagePath = if (imageBytes != null) {
//            if (imageName.isNullOrBlank())
//                throw IllegalArgumentException("Image name missing")
//
//            saveProfileImage(
////                employeeId = formData["employeeId"]!!,
////                originalName = imageName,
////                bytes = imageBytes
//                employeeId = formData["employeeId"]!!,
//                bytes = imageBytes,
//                contentType = imageContentType
//            )
//        } else null
//
//
//        val request = UpdateEmployeeRequest(
//            employeeName = formData["employeeName"]!!,
//            fatherName = formData["fatherName"]!!,
//            gender = formData["gender"]!!,
//
//            designationId = formData["designationId"]!!,
//            designationName = formData["designationName"]!!,
//            scale = formData["scale"]!!,
//
//            departmentId = formData["departmentId"]!!.toLong(),
//            departmentType = formData["departmentType"]!!,
//            departmentName = formData["departmentName"]!!,
//
//            domicile = formData["domicile"]!!,
//            cnic = formData["cnic"]!!,
//
//            dateOfBirth = formData["dateOfBirth"],
//            dateOfJoining = formData["dateOfJoining"],
//            dateOfLeaving = formData["dateOfLeaving"],
//            retirementDate = formData["retirementDate"],
//
//            qualification = formData["qualification"],
//            researchPaper = formData["researchPaper"],
//            experience = formData["experience"],
//
//            mobileNumber = formData["mobileNumber"]!!,
//            address = formData["address"]!!,
//
//            role = formData["role"]!!,
//            employeeStatus = formData["employeeStatus"]!!,
//            status = formData["status"],
//            email = formData["email"]!!
//        )
//
//        /* 🔥 CALL OLD FUNCTION (UNCHANGED) */
//        updateEmployee(employeeId, request)
//
//        /* 🔥 Update image path only if new image sent */
//        if (imagePath != null) {
//            updateProfileImagePath(employeeId, imagePath)
//        }
//    }

    fun updateEmployeeMultipart(
        employeeId: String,
        formData: Map<String, String>,
        imageBytes: ByteArray?,
        imageContentType: String?
    ) {

        val imagePath =
            if (imageBytes != null) {
                saveProfileImage(
                    employeeId = employeeId,
                    bytes = imageBytes,
                    contentType = imageContentType
                )
            } else null

        val request = UpdateEmployeeRequest(
            employeeName = formData["employeeName"]!!,
            fatherName = formData["fatherName"]!!,
            gender = formData["gender"]!!,

            designationId = formData["designationId"]!!,
            designationName = formData["designationName"]!!,
            scale = formData["scale"]!!,

            departmentId = formData["departmentId"]!!.toLong(),
            departmentType = formData["departmentType"]!!,
            departmentName = formData["departmentName"]!!,

            domicile = formData["domicile"]!!,
            cnic = formData["cnic"]!!,

            dateOfBirth = formData["dateOfBirth"],
            dateOfJoining = formData["dateOfJoining"],
            dateOfLeaving = formData["dateOfLeaving"],
            retirementDate = formData["retirementDate"],

            qualification = formData["qualification"],
            researchPaper = formData["researchPaper"],
            experience = formData["experience"],

            mobileNumber = formData["mobileNumber"]!!,
            address = formData["address"]!!,

            role = formData["role"]!!,
            employeeStatus = formData["employeeStatus"]!!,
            status = formData["status"],
            email = formData["email"]!!
        )

        updateEmployee(employeeId, request)

        if (imagePath != null) {
            updateProfileImagePath(employeeId, imagePath)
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

//    private fun saveProfileImage(
//        employeeId: String,
//        originalName: String,
//        bytes: ByteArray
//    ): String {
//
//        val ext = originalName.substringAfterLast('.').lowercase()
//        if (ext !in listOf("jpg", "jpeg", "png"))
//            throw IllegalArgumentException("Only JPG/JPEG/PNG allowed")
//
//        if (bytes.size > 2 * 1024 * 1024)
//            throw IllegalArgumentException("Image size exceeds 2MB")
//
//        val dir = File("uploads/profile-images")
//        if (!dir.exists()) dir.mkdirs()
//
//        val fileName = "$employeeId-${UUID.randomUUID()}.$ext"
//        File(dir, fileName).writeBytes(bytes)
//
//        return "/uploads/profile-images/$fileName"
//    }

    private fun saveProfileImage(
        employeeId: String,
        bytes: ByteArray,
        contentType: String?
    ): String {

        if (contentType !in listOf("image/jpeg", "image/png")) {
            throw IllegalArgumentException("Only JPG/JPEG/PNG images are allowed")
        }

        val extension = when (contentType) {
            "image/jpeg" -> "jpg"
            "image/png" -> "png"
            else -> throw IllegalArgumentException("Invalid image type")
        }

        if (bytes.size > 2 * 1024 * 1024) {
            throw IllegalArgumentException("Image size exceeds 2MB")
        }

        val dir = File("uploads/profile-images")
        if (!dir.exists()) dir.mkdirs()

        val fileName = "$employeeId-${UUID.randomUUID()}.$extension"
        File(dir, fileName).writeBytes(bytes)

        return "/uploads/profile-images/$fileName"
    }


    private fun updateProfileImagePath(
        employeeId: String,
        imagePath: String
    ) = transaction {
        EmployeesTable.update({ EmployeesTable.employeeid eq employeeId }) {
            it[profileimagepath] = imagePath
        }
    }


    private fun validateEmployeeDates(
        dateOfBirth: String?,
        dateOfJoining: String?,
        dateOfLeaving: String?,
        retirementDate: String?
    ) {
        val today = LocalDate.now()

        val dob = dateOfBirth?.let(LocalDate::parse)
        val doj = dateOfJoining?.let(LocalDate::parse)
        val dol = dateOfLeaving?.let(LocalDate::parse)
        val dor = retirementDate?.let(LocalDate::parse)

        /* ================= DATE OF BIRTH ================= */

        if (dob != null && dob.isAfter(today)) {
            throw IllegalArgumentException(
                "Date of birth must be before today"
            )
        }

        /* ================= DATE OF JOINING ================= */

        if (doj != null && doj.isAfter(today)) {
            throw IllegalArgumentException(
                "Date of joining must be before today"
            )
        }

        if (dob != null && doj != null && doj.isBefore(dob)) {
            throw IllegalArgumentException(
                "Date of joining must be after date of birth"
            )
        }

        /* ================= DATE OF LEAVING (TEMPORARY LEAVE) ================= */

        if (dol != null && doj == null) {
            throw IllegalArgumentException(
                "Date of joining is required when date of leaving is provided"
            )
        }

        if (dol != null && doj != null && dol.isBefore(doj)) {
            throw IllegalArgumentException(
                "Date of leaving must be after date of joining"
            )
        }

        /* ================= RETIREMENT DATE ================= */

        if (dor != null && doj == null) {
            throw IllegalArgumentException(
                "Date of joining is required when retirement date is provided"
            )
        }

        if (dor != null && doj != null && dor.isBefore(doj)) {
            throw IllegalArgumentException(
                "Retirement date must be after date of joining"
            )
        }

        if (dor != null && dor.isBefore(today)) {
            throw IllegalArgumentException(
                "Retirement date must be a future date"
            )
        }

        /* ================= LEAVE vs RETIREMENT ================= */

        if (dol != null && dor != null && dol.isAfter(dor)) {
            throw IllegalArgumentException(
                "Date of leaving (temporary leave) must be before retirement date"
            )
        }
    }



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
