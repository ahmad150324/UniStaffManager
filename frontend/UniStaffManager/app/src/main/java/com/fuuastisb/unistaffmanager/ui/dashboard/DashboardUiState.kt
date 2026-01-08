package com.fuuastisb.unistaffmanager.ui.dashboard

data class DashboardUiState(
    val email: String = "",
    val role: String = "",
    val dashboardItems: List<DashboardItem> = emptyList()
)
