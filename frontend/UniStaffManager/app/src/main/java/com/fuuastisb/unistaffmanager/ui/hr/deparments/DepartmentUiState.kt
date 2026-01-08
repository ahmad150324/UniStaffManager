package com.fuuastisb.unistaffmanager.ui.hr.deparments

import com.fuuastisb.unistaffmanager.data.model.department.Department

data class DepartmentUiState(
    val departments: List<Department> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val showDialog: Boolean = false,
    val selectedDepartment: Department? = null
)
