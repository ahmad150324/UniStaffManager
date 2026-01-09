package com.fuuastisb.unistaffmanager.ui.hr.employees

import android.net.Uri
import com.fuuastisb.unistaffmanager.data.model.department.Department
import com.fuuastisb.unistaffmanager.data.model.designation.Designation
import com.fuuastisb.unistaffmanager.data.model.employee.Employee

data class EmployeeUiState(

    val employees: List<Employee> = emptyList(),
    val searchQuery: String = "",
    val isLoadingList: Boolean = false,

    val showForm: Boolean = false,
    val isEditMode: Boolean = false,
    val isLoadingForm: Boolean = false,
    val editingEmployeeId: String? = null,

    val departments: List<Department> = emptyList(),
    val designations: List<Designation> = emptyList(),

    val employeeId: String = "",
    val employeeName: String = "",
    val fatherName: String = "",
    val gender: String = "Male",

    val email: String = "",
    val password: String = "",

    val role: String = "Employee",
    val employeeStatus: String = "Active",

//    val selectedDepartmentId: Long? = null,
    val selectedDepartmentId: Int? = null,

    val selectedDesignationId: String? = null,

    val domicile: String = "",
    val cnic: String = "",
    val mobileNumber: String = "",
    val address: String = "",

    val dateOfBirth: String? = null,
    val dateOfJoining: String? = null,
    val dateOfLeaving: String? = null,
    val retirementDate: String? = null,

    val qualification: String = "",
    val researchPaper: String = "",
    val experience: String = "",

    val isSubmitting: Boolean = false,
    val formError: String? = null,
    val profileImageUri: Uri? = null,
    val profileImageUrl: String? = null
)


