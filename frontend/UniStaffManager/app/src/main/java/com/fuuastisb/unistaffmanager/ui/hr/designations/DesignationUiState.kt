package com.fuuastisb.unistaffmanager.ui.hr.designations

import com.fuuastisb.unistaffmanager.data.model.designation.Designation

data class DesignationUiState(
    val designations: List<Designation> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val showDialog: Boolean = false,
    val selectedDesignation: Designation? = null
)