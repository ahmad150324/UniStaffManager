package com.fuuastisb.unistaffmanager.ui.dashboard

import com.fuuastisb.unistaffmanager.R
import com.fuuastisb.unistaffmanager.ui.navigation.Routes

class DashboardViewModel {

    fun getDashboardItems(role: String, email: String): List<DashboardItem> {

        val commonItems = listOf(
            DashboardItem("Profile", R.drawable.profile1, "profile"),
            DashboardItem("Attendance", R.drawable.attendance1, "attendance"),
            DashboardItem("Apply Leave", R.drawable.leave1, "apply_leave"),
            DashboardItem("Leave History", R.drawable.leaverecord, "leave_history"),
            DashboardItem("View Salary", R.drawable.salary1, "salary"),
            DashboardItem("Notifications", R.drawable.bell, "notifications")
        )

        val leaveApproval = DashboardItem(
            "Leave Requests",
            R.drawable.manageleave,
            "leave_requests"
        )

        val hrExtras = listOf(
            // Note: these are route templates; MainScaffold wraps them with email/role when navigating
            DashboardItem("Manage Employees", R.drawable.manageemployee1, Routes.MANAGE_EMPLOYEES),
            DashboardItem("Manage Departments", R.drawable.managedept1, Routes.MANAGE_DEPARTMENTS),
            DashboardItem("Manage Designations", R.drawable.managedept1, Routes.MANAGE_DESIGNATIONS)
        )

        val accountsExtra = DashboardItem(
            "Manage Salaries",
            R.drawable.salary1,
            "manage_salary"
        )

        return when (role) {
            "HOD", "Registrar", "IC", "VC" -> commonItems + leaveApproval

            // HR dashboard: keep common items + approvals + HR management
            "Director HR" -> commonItems + leaveApproval + hrExtras

            "Director Accounts" -> commonItems + accountsExtra

            else -> commonItems
        }
    }
}
