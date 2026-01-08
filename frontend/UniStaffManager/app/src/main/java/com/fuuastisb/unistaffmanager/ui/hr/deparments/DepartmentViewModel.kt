package com.fuuastisb.unistaffmanager.ui.hr.deparments

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fuuastisb.unistaffmanager.data.model.department.*
import com.fuuastisb.unistaffmanager.data.remote.BasicResponse
import com.fuuastisb.unistaffmanager.data.remote.RetrofitClient
import kotlinx.coroutines.launch

class DepartmentViewModel : ViewModel() {

    var uiState = androidx.compose.runtime.mutableStateOf(DepartmentUiState())
        private set

    private val api = RetrofitClient.departmentApi

    init {
        loadDepartments()
    }

    fun loadDepartments() {
        viewModelScope.launch {
            uiState.value = uiState.value.copy(isLoading = true)
            try {
                val response = api.getDepartments()
                if (response.isSuccessful) {
                    uiState.value = uiState.value.copy(
                        departments = response.body() ?: emptyList(),
                        isLoading = false
                    )
                } else {
                    uiState.value = uiState.value.copy(
                        error = "Failed to load departments",
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                uiState.value = uiState.value.copy(
                    error = "Server error",
                    isLoading = false
                )
            }
        }
    }

    fun openAddDialog() {
        uiState.value = uiState.value.copy(
            showDialog = true,
            selectedDepartment = null
        )
    }

    fun openUpdateDialog(dept: Department) {
        uiState.value = uiState.value.copy(
            showDialog = true,
            selectedDepartment = dept
        )
    }

    fun closeDialog() {
        uiState.value = uiState.value.copy(showDialog = false)
    }

    fun createDepartment(req: CreateDepartmentRequest, onResult: (String) -> Unit) {
        viewModelScope.launch {
            val res = api.createDepartment(req)
            if (res.isSuccessful) {
                onResult("Department added successfully")
                closeDialog()
                loadDepartments()
            } else {
                onResult("Department already exists")
            }
        }
    }

    fun updateDepartment(id: Int, req: UpdateDepartmentRequest, onResult: (String) -> Unit) {
        viewModelScope.launch {
            val res = api.updateDepartment(id, req)
            if (res.isSuccessful) {
                onResult("Department updated successfully")
                closeDialog()
                loadDepartments()
            } else {
                val rawError = res.errorBody()?.string() ?: ""
                val plainText = try {
                    // Parse JSON to get just the message string
                    com.google.gson.Gson().fromJson(rawError, BasicResponse::class.java).message
                } catch (e: Exception) {
                    "Update failed"
                }
                onResult(plainText)
            }
        }
    }

    fun deleteDepartment(id: Int, onResult: (String) -> Unit) {
        viewModelScope.launch {
            val res = api.deleteDepartment(id)
            if (res.isSuccessful) {
                onResult("Department deleted successfully")
                loadDepartments()
            } else {
                onResult("Delete failed")
            }
        }
    }
}
