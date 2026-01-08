package com.fuuastisb.unistaffmanager.ui.dashboard

import com.fuuastisb.unistaffmanager.R
import com.fuuastisb.unistaffmanager.ui.navigation.Routes

class DashboardViewModel {

    fun getDashboardItems(role: String, email: String): List<DashboardItem> {

        val homeItem = DashboardItem("Home", R.drawable.uni_logo, Routes.dashboard(email, role))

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
            "HOD", "Registrar", "IC", "VC", "Director HR" ->
                commonItems + leaveApproval +
                        if (role == "Director HR") hrExtras else emptyList()

            "Director Accounts" ->
                commonItems + accountsExtra

            else -> commonItems
        }
    }
}

