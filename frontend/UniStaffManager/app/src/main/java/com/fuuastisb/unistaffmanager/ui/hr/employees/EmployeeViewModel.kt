package com.fuuastisb.unistaffmanager.ui.hr.employees

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
//import com.fuuastisb.unistaffmanager.data.model.employee.CreateEmployeeRequest
//import com.fuuastisb.unistaffmanager.data.model.employee.UpdateEmployeeRequest
import com.fuuastisb.unistaffmanager.data.model.employee.Employee
import com.fuuastisb.unistaffmanager.data.repository.EmployeeRepository
import kotlinx.coroutines.launch
import java.util.regex.Pattern
import com.fuuastisb.unistaffmanager.data.model.employee.CreateEmployeeRequest
import com.fuuastisb.unistaffmanager.data.model.employee.UpdateEmployeeRequest


class EmployeeViewModel(
    private val repository: EmployeeRepository
) : ViewModel() {

    var uiState = mutableStateOf(EmployeeUiState())
        private set

    fun loadEmployees() {
        viewModelScope.launch {
            uiState.value = uiState.value.copy(isLoadingList = true)
            try {
                val departments = repository.getDepartments()
                val designations = repository.getDesignations()
                val employees = repository.getEmployees(
                    uiState.value.searchQuery.takeIf { it.isNotBlank() }
                )

                uiState.value = uiState.value.copy(
                    employees = employees,
                    departments = departments,
                    designations = designations,
                    isLoadingList = false
                )
            } catch (e: Exception) {
                uiState.value = uiState.value.copy(
                    isLoadingList = false,
                    formError = e.message
                )
            }
        }
    }

    fun onSearchChange(query: String) {
        uiState.value = uiState.value.copy(searchQuery = query)
        loadEmployees()
    }

    fun openAddForm() {
//        uiState.value = EmployeeUiState(
//            showForm = true,
//            isEditMode = false,
//            departments = uiState.value.departments,
//            designations = uiState.value.designations
//        )
        uiState.value = uiState.value.copy(
            showForm = true,
            isEditMode = false,
            isSubmitting = false,
            editingEmployeeId = null,

            employeeId = "",
            employeeName = "",
            fatherName = "",
            gender = "Male",
            email = "",
            password = "",
            role = "Employee",
            employeeStatus = "Active",

            selectedDepartmentId = null,
            selectedDesignationId = null,

            domicile = "",
            cnic = "",
            mobileNumber = "",
            address = "",

            dateOfBirth = null,
            dateOfJoining = null,
            dateOfLeaving = null,
            retirementDate = null,

            qualification = "",
            researchPaper = "",
            experience = "",

            formError = null
        )
    }

    fun openEditForm(employee: Employee) {
        uiState.value = uiState.value.copy(
            isLoadingForm = true,
            showForm = false
        )

        viewModelScope.launch {
            try {
                val departments = repository.getDepartments()
                val designations = repository.getDesignations()

                uiState.value = uiState.value.copy(
                    showForm = true,
                    isLoadingForm = false,
                    isEditMode = true,
                    isSubmitting = false,
                    editingEmployeeId = employee.employeeId ?: "",

                    departments = departments,
                    designations = designations,

                    employeeId = employee.employeeId ?: "",
                    employeeName = employee.employeeName ?: "",
                    fatherName = employee.fatherName ?: "",
                    gender = employee.gender ?: "Male",
                    email = employee.email ?: "",
                    role = employee.role ?: "Employee",
                    employeeStatus = employee.employeeStatus ?: "Active",

                    selectedDepartmentId = employee.departmentId?.toInt(),
                    selectedDesignationId = employee.designationId,

                    domicile = employee.domicile ?: "",
                    cnic = employee.cnic ?: "",
                    mobileNumber = employee.mobileNumber ?: "",
                    address = employee.address ?: "",

                    dateOfBirth = employee.dateOfBirth,
                    dateOfJoining = employee.dateOfJoining,
                    dateOfLeaving = employee.dateOfLeaving,
                    retirementDate = employee.retirementDate,

                    qualification = employee.qualification ?: "",
                    researchPaper = employee.researchPaper ?: "",
                    experience = employee.experience ?: "",
                    formError = null
                )
            } catch (e: Exception) {
                uiState.value = uiState.value.copy(
                    isLoadingForm = false,
                    formError = e.message
                )
            }
        }
    }

    fun closeForm() {
        uiState.value = uiState.value.copy(showForm = false, formError = null)
    }

    fun updateField(update: EmployeeUiState.() -> EmployeeUiState) {
        uiState.value = uiState.value.update()
    }

    private fun validate(): String? {
        if (uiState.value.employeeName.isBlank())
            return "Employee name is required"

        if (uiState.value.email.isNotBlank()) {
            val emailRegex =
                Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
            if (!emailRegex.matcher(uiState.value.email).matches())
                return "Invalid email format"
        }

        if (!uiState.value.isEditMode && uiState.value.password.length < 8)
            return "Password must be at least 8 characters"

        if (uiState.value.cnic.isNotBlank()) {
            val cnicRegex = Regex("\\d{5}-\\d{7}-\\d")
            if (!cnicRegex.matches(uiState.value.cnic))
                return "CNIC format must be xxxxx-xxxxxxx-x"
        }

        if (uiState.value.selectedDepartmentId == null)
            return "Department is required"

        if (uiState.value.selectedDesignationId == null)
            return "Designation is required"

        return null
    }

//    fun submit(
//        context: Context,
//        onSuccess: () -> Unit
//    ) {
//        val error = validate()
//        if (error != null) {
//            uiState.value = uiState.value.copy(formError = error)
//            return
//        }
//
//        viewModelScope.launch {
//            uiState.value = uiState.value.copy(isSubmitting = true)
//
//            try {
//                val department = uiState.value.departments.first {
//                    it.departmentId == uiState.value.selectedDepartmentId
//                }
//
//                val designation = uiState.value.designations.first {
//                    it.designationId == uiState.value.selectedDesignationId
//                }
//
//                if (uiState.value.isEditMode) {
//                    repository.updateEmployee(
//                        uiState.value.editingEmployeeId!!,
//                        UpdateEmployeeRequest(
//                            employeeName = uiState.value.employeeName,
//                            fatherName = uiState.value.fatherName,
//                            gender = uiState.value.gender,
//                            email = uiState.value.email,
//                            role = uiState.value.role,
//                            employeeStatus = uiState.value.employeeStatus,
//
//                            designationId = designation.designationId,
//                            designationName = designation.designationName,
//                            scale = designation.scale,
//
//                            departmentId = department.departmentId.toLong(),
//                            departmentName = department.departmentName,
//                            departmentType = department.departmentType,
//
//                            domicile = uiState.value.domicile,
//                            cnic = uiState.value.cnic,
//                            mobileNumber = uiState.value.mobileNumber,
//                            address = uiState.value.address,
//
//                            dateOfBirth = uiState.value.dateOfBirth,
//                            dateOfJoining = uiState.value.dateOfJoining,
//                            dateOfLeaving = uiState.value.dateOfLeaving,
//                            retirementDate = uiState.value.retirementDate,
//
//                            qualification = uiState.value.qualification,
//                            researchPaper = uiState.value.researchPaper,
//                            experience = uiState.value.experience
//                        )
//                    )
//                } else {
//                    repository.createEmployee(
//                        CreateEmployeeRequest(
//                            employeeId = uiState.value.employeeId,
//                            employeeName = uiState.value.employeeName,
//                            fatherName = uiState.value.fatherName,
//                            gender = uiState.value.gender,
//                            email = uiState.value.email,
//                            password = uiState.value.password,
//                            role = uiState.value.role,
//                            employeeStatus = uiState.value.employeeStatus,
//
//                            designationId = designation.designationId,
//                            designationName = designation.designationName,
//                            scale = designation.scale,
//
//                            departmentId = department.departmentId.toLong(),
//                            departmentName = department.departmentName,
//                            departmentType = department.departmentType,
//
//                            domicile = uiState.value.domicile,
//                            cnic = uiState.value.cnic,
//                            mobileNumber = uiState.value.mobileNumber,
//                            address = uiState.value.address,
//
//                            dateOfBirth = uiState.value.dateOfBirth,
//                            dateOfJoining = uiState.value.dateOfJoining,
//                            dateOfLeaving = uiState.value.dateOfLeaving,
//                            retirementDate = uiState.value.retirementDate,
//
//                            qualification = uiState.value.qualification,
//                            researchPaper = uiState.value.researchPaper,
//                            experience = uiState.value.experience
//                        )
//                    )
//                }
//
//                uiState.value = uiState.value.copy(isSubmitting = false)
//                closeForm()
//                loadEmployees()
//                onSuccess()
//
//            } catch (e: Exception) {
//                uiState.value = uiState.value.copy(
//                    isSubmitting = false,
//                    formError = e.message
//                )
//            }
//        }
//    }

    fun submit(
        context: Context,
        onSuccess: () -> Unit
    ) {
        val error = validate()
        if (error != null) {
            uiState.value = uiState.value.copy(formError = error)
            return
        }

        viewModelScope.launch {
            uiState.value = uiState.value.copy(isSubmitting = true)

            try {
                val department = uiState.value.departments.first {
                    it.departmentId == uiState.value.selectedDepartmentId
                }

                val designation = uiState.value.designations.first {
                    it.designationId == uiState.value.selectedDesignationId
                }

                if (uiState.value.isEditMode) {

                    repository.updateEmployeeMultipart(
                        context = context,
                        employeeId = uiState.value.editingEmployeeId!!,

                        employeeName = uiState.value.employeeName,
                        fatherName = uiState.value.fatherName,
                        gender = uiState.value.gender,
                        email = uiState.value.email,
                        role = uiState.value.role,

                        designationId = designation.designationId,
                        designationName = designation.designationName,
                        scale = designation.scale,

                        departmentId = department.departmentId.toLong(),
                        departmentName = department.departmentName,
                        departmentType = department.departmentType,

                        domicile = uiState.value.domicile,
                        cnic = uiState.value.cnic,
                        mobileNumber = uiState.value.mobileNumber,
                        address = uiState.value.address,

                        dateOfBirth = uiState.value.dateOfBirth,
                        dateOfJoining = uiState.value.dateOfJoining,
                        dateOfLeaving = uiState.value.dateOfLeaving,
                        retirementDate = uiState.value.retirementDate,

                        qualification = uiState.value.qualification,
                        researchPaper = uiState.value.researchPaper,
                        experience = uiState.value.experience,

                        employeeStatus = uiState.value.employeeStatus,
                        profileImageUri = uiState.value.profileImageUri
                    )

                } else {

                    repository.createEmployeeMultipart(
                        context = context,

                        employeeId = uiState.value.employeeId,
                        employeeName = uiState.value.employeeName,
                        fatherName = uiState.value.fatherName,
                        gender = uiState.value.gender,
                        email = uiState.value.email,
                        password = uiState.value.password,
                        role = uiState.value.role,

                        designationId = designation.designationId,
                        designationName = designation.designationName,
                        scale = designation.scale,

                        departmentId = department.departmentId.toLong(),
                        departmentName = department.departmentName,
                        departmentType = department.departmentType,

                        domicile = uiState.value.domicile,
                        cnic = uiState.value.cnic,
                        mobileNumber = uiState.value.mobileNumber,
                        address = uiState.value.address,

                        dateOfBirth = uiState.value.dateOfBirth,
                        dateOfJoining = uiState.value.dateOfJoining,
                        dateOfLeaving = uiState.value.dateOfLeaving,
                        retirementDate = uiState.value.retirementDate,

                        qualification = uiState.value.qualification,
                        researchPaper = uiState.value.researchPaper,
                        experience = uiState.value.experience,

                        employeeStatus = uiState.value.employeeStatus,
                        profileImageUri = uiState.value.profileImageUri
                    )
                }

                uiState.value = uiState.value.copy(isSubmitting = false)
                closeForm()
                loadEmployees()
                onSuccess()

            } catch (e: Exception) {
                uiState.value = uiState.value.copy(
                    isSubmitting = false,
                    formError = e.message
                )
            }
        }
    }


    fun deleteEmployee(employeeId: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.deleteEmployee(employeeId)
                loadEmployees()
                onSuccess()
            } catch (e: Exception) {
                uiState.value = uiState.value.copy(formError = e.message)
            }
        }
    }
}

