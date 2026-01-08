package com.fuuastisb.unistaffmanager.ui.hr.designations

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fuuastisb.unistaffmanager.data.model.designation.*
import com.fuuastisb.unistaffmanager.data.remote.BasicResponse
import com.fuuastisb.unistaffmanager.data.remote.RetrofitClient
import com.google.gson.Gson
import kotlinx.coroutines.launch

class DesignationViewModel : ViewModel() {
    var uiState = mutableStateOf(DesignationUiState())
        private set

    private val api = RetrofitClient.designationApi

    init { loadDesignations() }

    fun loadDesignations() {
        viewModelScope.launch {
            uiState.value = uiState.value.copy(isLoading = true)
            try {
                val response = api.getDesignations()
                if (response.isSuccessful) {
                    uiState.value = uiState.value.copy(designations = response.body() ?: emptyList(), isLoading = false)
                }
            } catch (e: Exception) {
                uiState.value = uiState.value.copy(error = "Server error", isLoading = false)
            }
        }
    }

    fun openAddDialog() { uiState.value = uiState.value.copy(showDialog = true, selectedDesignation = null) }
    fun openUpdateDialog(d: Designation) { uiState.value = uiState.value.copy(showDialog = true, selectedDesignation = d) }
    fun closeDialog() { uiState.value = uiState.value.copy(showDialog = false) }

    fun createDesignation(req: CreateDesignationRequest, onResult: (String) -> Unit) {
        viewModelScope.launch {
            val res = api.createDesignation(req)
            handleResponse(res, "Added", onResult)
        }
    }

    fun updateDesignation(id: String, req: UpdateDesignationRequest, onResult: (String) -> Unit) {
        viewModelScope.launch {
            val res = api.updateDesignation(id, req)
            handleResponse(res, "Updated", onResult)
        }
    }

    fun deleteDesignation(id: String, onResult: (String) -> Unit) {
        viewModelScope.launch {
            val res = api.deleteDesignation(id)
            if (res.isSuccessful) { onResult("Deleted successfully"); loadDesignations() }
        }
    }

    private fun handleResponse(res: retrofit2.Response<Unit>, action: String, onResult: (String) -> Unit) {
        if (res.isSuccessful) {
            onResult("Designation $action successfully")
            closeDialog()
            loadDesignations()
        } else {
            val rawError = res.errorBody()?.string() ?: ""
            val message = try {
                Gson().fromJson(rawError, BasicResponse::class.java).message
            } catch (e: Exception) { "Operation failed" }
            onResult(message)
        }
    }
}