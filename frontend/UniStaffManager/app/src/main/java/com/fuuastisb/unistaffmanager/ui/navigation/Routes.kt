package com.fuuastisb.unistaffmanager.ui.navigation

object Routes {
    const val LOGIN = "login"
    const val FORGOT_PASSWORD = "forgot_password"
    const val CHANGE_PASSWORD = "change_password/{email}" // Define parameter in route
    fun changePassword(email: String) = "change_password/$email" // Helper for navigation
    const val DASHBOARD = "dashboard/{email}/{role}"
    fun dashboard(email: String, role: String) = "dashboard/$email/$role"
    // route with argument
    const val RESET_PASSWORD = "reset_password/{email}"

    const val MANAGE_DESIGNATIONS = "manage_designations/{email}/{role}"
    fun manageDesignations(email: String, role: String) = "manage_designations/$email/$role"

    const val MANAGE_DEPARTMENTS = "manage_departments/{email}/{role}"
    fun manageDepartments(email: String, role: String) = "manage_departments/$email/$role"
    // helper function (VERY CLEAN)
    fun resetPassword(email: String) = "reset_password/$email"

    // In Routes.kt
    const val MANAGE_EMPLOYEES = "manage_employees/{email}/{role}"
    fun manageEmployees(email: String, role: String) = "manage_employees/$email/$role"


}
