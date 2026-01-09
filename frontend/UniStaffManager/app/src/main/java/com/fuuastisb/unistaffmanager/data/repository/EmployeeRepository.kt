package com.fuuastisb.unistaffmanager.data.repository

import com.fuuastisb.unistaffmanager.data.model.employee.CreateEmployeeRequest
import com.fuuastisb.unistaffmanager.data.model.employee.UpdateEmployeeRequest
import com.fuuastisb.unistaffmanager.data.remote.EmployeeApi
import com.fuuastisb.unistaffmanager.data.remote.DepartmentApi
import com.fuuastisb.unistaffmanager.data.remote.DesignationApi
import com.fuuastisb.unistaffmanager.data.model.employee.Employee
import com.fuuastisb.unistaffmanager.data.model.department.Department
import com.fuuastisb.unistaffmanager.data.model.designation.Designation
import org.json.JSONObject
import android.content.Context
import android.net.Uri
import android.util.Log
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class EmployeeRepository(
    private val api: EmployeeApi,
    private val departmentApi: DepartmentApi,
    private val designationApi: DesignationApi
) {

    // Helper function to extract message from JSON error response
    private fun extractErrorMessage(errorBody: String?): String {
        if (errorBody == null) return "An error occurred"

        return try {
            val json = JSONObject(errorBody)
            json.optString("message", errorBody)
        } catch (e: Exception) {
            // If it's not JSON, return as is
            errorBody
        }
    }


    /* ================= MULTIPART HELPERS ================= */

    private fun String.toPart(): RequestBody =
        this.toRequestBody("text/plain".toMediaType())

    private fun String?.toOptionalPart(): RequestBody? =
        this?.toRequestBody("text/plain".toMediaType())

    private fun uriToMultipart(
        context: Context,
        uri: Uri,
        partName: String
    ): MultipartBody.Part {

        val resolver = context.contentResolver
        val mimeType = resolver.getType(uri)

        android.util.Log.d("UPLOAD_DEBUG", "URI = $uri")
        android.util.Log.d("UPLOAD_DEBUG", "MIME = $mimeType")

        val inputStream = context.contentResolver.openInputStream(uri)
            ?: throw IllegalArgumentException("Unable to read image")

        val tempFile = File.createTempFile("upload_", ".tmp")
        tempFile.outputStream().use { output ->
            inputStream.copyTo(output)
        }

//        val requestBody = tempFile.asRequestBody("image/*".toMediaType())
        val finalMimeType = when (mimeType) {
            "image/jpeg", "image/jpg" -> "image/jpeg"
            "image/png" -> "image/png"
            else -> throw IllegalArgumentException("Only JPG/JPEG/PNG images are allowed")
        }

        val requestBody = tempFile.asRequestBody(
            finalMimeType.toMediaType()
        )

        Log.d("UPLOAD_DEBUG", "FINAL MIME SENT = $finalMimeType")


        return MultipartBody.Part.createFormData(
            partName,
            tempFile.name,
            requestBody
        )
    }


    suspend fun getEmployees(search: String? = null): List<Employee> {
        return api.getEmployees(search)
    }

//    suspend fun createEmployee(request: CreateEmployeeRequest) {
//        val response = api.createEmployee(request)
//        if (!response.isSuccessful) {
//            val errorBody = response.errorBody()?.string()
//            val errorMessage = extractErrorMessage(errorBody)
//            throw IllegalStateException(errorMessage)
//        }
//    }

    suspend fun createEmployeeMultipart(
        context: Context,

        employeeId: String,
        employeeName: String,
        fatherName: String,
        gender: String,
        email: String,
        password: String,
        role: String,

        designationId: String,
        designationName: String,
        scale: String,

        departmentId: Long,
        departmentName: String,
        departmentType: String,

        domicile: String,
        cnic: String,
        mobileNumber: String,
        address: String,

        dateOfBirth: String?,
        dateOfJoining: String?,
        dateOfLeaving: String?,
        retirementDate: String?,

        qualification: String?,
        researchPaper: String?,
        experience: String?,

        employeeStatus: String,
        profileImageUri: Uri?
    ) {
        val imagePart = profileImageUri?.let {
            uriToMultipart(context, it, "profileImage")
        }

        val response = api.createEmployeeMultipart(
            employeeId = employeeId.toPart(),
            employeeName = employeeName.toPart(),
            fatherName = fatherName.toPart(),
            gender = gender.toPart(),
            email = email.toPart(),
            password = password.toPart(),
            role = role.toPart(),

            designationId = designationId.toPart(),
            designationName = designationName.toPart(),
            scale = scale.toPart(),

            departmentId = departmentId.toString().toPart(),
            departmentName = departmentName.toPart(),
            departmentType = departmentType.toPart(),

            domicile = domicile.toPart(),
            cnic = cnic.toPart(),
            mobileNumber = mobileNumber.toPart(),
            address = address.toPart(),

            dateOfBirth = dateOfBirth.toOptionalPart(),
            dateOfJoining = dateOfJoining.toOptionalPart(),
            dateOfLeaving = dateOfLeaving.toOptionalPart(),
            retirementDate = retirementDate.toOptionalPart(),

            qualification = qualification.toOptionalPart(),
            researchPaper = researchPaper.toOptionalPart(),
            experience = experience.toOptionalPart(),

            employeeStatus = employeeStatus.toPart(),
            profileImage = imagePart
        )

        if (!response.isSuccessful) {
            val errorBody = response.errorBody()?.string()
            throw IllegalStateException(extractErrorMessage(errorBody))
        }
    }


//    suspend fun updateEmployee(employeeId: String, request: UpdateEmployeeRequest) {
//        val response = api.updateEmployee(employeeId, request)
//        if (!response.isSuccessful) {
//            val errorBody = response.errorBody()?.string()
//            val errorMessage = extractErrorMessage(errorBody)
//            throw IllegalStateException(errorMessage)
//        }
//    }
    suspend fun updateEmployeeMultipart(
        context: Context,
        employeeId: String,

        employeeName: String,
        fatherName: String,
        gender: String,
        email: String,
        role: String,

        designationId: String,
        designationName: String,
        scale: String,

        departmentId: Long,
        departmentName: String,
        departmentType: String,

        domicile: String,
        cnic: String,
        mobileNumber: String,
        address: String,

        dateOfBirth: String?,
        dateOfJoining: String?,
        dateOfLeaving: String?,
        retirementDate: String?,

        qualification: String?,
        researchPaper: String?,
        experience: String?,

        employeeStatus: String,
        profileImageUri: Uri?
    ) {
        val imagePart = profileImageUri?.let {
            uriToMultipart(context, it, "profileImage")
        }

        val response = api.updateEmployeeMultipart(
            employeeId = employeeId,

            employeeName = employeeName.toPart(),
            fatherName = fatherName.toPart(),
            gender = gender.toPart(),
            email = email.toPart(),
            role = role.toPart(),

            designationId = designationId.toPart(),
            designationName = designationName.toPart(),
            scale = scale.toPart(),

            departmentId = departmentId.toString().toPart(),
            departmentName = departmentName.toPart(),
            departmentType = departmentType.toPart(),

            domicile = domicile.toPart(),
            cnic = cnic.toPart(),
            mobileNumber = mobileNumber.toPart(),
            address = address.toPart(),

            dateOfBirth = dateOfBirth.toOptionalPart(),
            dateOfJoining = dateOfJoining.toOptionalPart(),
            dateOfLeaving = dateOfLeaving.toOptionalPart(),
            retirementDate = retirementDate.toOptionalPart(),

            qualification = qualification.toOptionalPart(),
            researchPaper = researchPaper.toOptionalPart(),
            experience = experience.toOptionalPart(),

            employeeStatus = employeeStatus.toPart(),
            profileImage = imagePart
        )

        if (!response.isSuccessful) {
            val errorBody = response.errorBody()?.string()
            throw IllegalStateException(extractErrorMessage(errorBody))
        }
    }


    suspend fun deleteEmployee(employeeId: String) {
        val response = api.deleteEmployee(employeeId)
        if (!response.isSuccessful) {
            val errorBody = response.errorBody()?.string()
            val errorMessage = extractErrorMessage(errorBody)
            throw IllegalStateException(errorMessage)
        }
    }

    suspend fun getDepartments(): List<Department> {
        val response = departmentApi.getDepartments()
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw IllegalStateException("Failed to load departments")
        }
    }

    suspend fun getDesignations(): List<Designation> {
        val response = designationApi.getDesignations()
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw IllegalStateException("Failed to load designations")
        }
    }
}

