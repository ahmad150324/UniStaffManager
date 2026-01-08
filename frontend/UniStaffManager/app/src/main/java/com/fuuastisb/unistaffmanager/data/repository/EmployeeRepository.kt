//package com.fuuastisb.unistaffmanager.data.repository
//
//import com.fuuastisb.unistaffmanager.data.model.department.Department
//import com.fuuastisb.unistaffmanager.data.model.designation.Designation
//import com.fuuastisb.unistaffmanager.data.model.employee.CreateEmployeeRequest
//import com.fuuastisb.unistaffmanager.data.model.employee.EmployeeUiModel
//import com.fuuastisb.unistaffmanager.data.model.employee.UpdateEmployeeRequest
//import com.fuuastisb.unistaffmanager.data.remote.DepartmentApi
//import com.fuuastisb.unistaffmanager.data.remote.DesignationApi
//import com.fuuastisb.unistaffmanager.data.remote.EmployeeApi
//
//class EmployeeRepository(
//    private val employeeApi: EmployeeApi,
//    private val departmentApi: DepartmentApi,
//    private val designationApi: DesignationApi
//) {
//
//    /* =======================
//       EMPLOYEES
//     ======================= */
//
//    suspend fun getEmployees(search: String?): List<EmployeeUiModel> {
//        return employeeApi.getEmployees(search)
//    }
//
//    suspend fun createEmployee(request: CreateEmployeeRequest) {
//        employeeApi.createEmployee(request)
//    }
//
//    suspend fun updateEmployee(employeeId: String, request: UpdateEmployeeRequest) {
//        employeeApi.updateEmployee(employeeId, request)
//    }
//
//
//
//    suspend fun deleteEmployee(employeeId: String) {
//        employeeApi.deleteEmployee(employeeId)
//    }
//
//    /* =======================
//       DEPARTMENTS
//     ======================= */
//
//    suspend fun getDepartments(): List<Department> {
//        val response = departmentApi.getDepartments()
//
//        if (response.isSuccessful) {
//            return response.body() ?: emptyList()
//        } else {
//            throw IllegalStateException(
//                response.errorBody()?.string() ?: "Failed to load departments"
//            )
//        }
//    }
//
//    /* =======================
//       DESIGNATIONS
//     ======================= */
//
//    suspend fun getDesignations(): List<Designation> {
//        val response = designationApi.getDesignations()
//
//        if (response.isSuccessful) {
//            return response.body() ?: emptyList()
//        } else {
//            throw IllegalStateException(
//                response.errorBody()?.string() ?: "Failed to load designations"
//            )
//        }
//    }
//}

package com.fuuastisb.unistaffmanager.data.repository

//import com.fuuastisb.unistaffmanager.data.model.employee.CreateEmployeeRequest
//import com.fuuastisb.unistaffmanager.data.remote.DepartmentApi
//import com.fuuastisb.unistaffmanager.data.remote.DesignationApi
//import com.fuuastisb.unistaffmanager.data.remote.api.EmployeeApi
//
//class EmployeeRepository(
//    private val employeeApi: EmployeeApi,
//    private val departmentApi: DepartmentApi,
//    private val designationApi: DesignationApi
//) {
//
//    suspend fun createEmployee(request: CreateEmployeeRequest) {
//        val response = employeeApi.createEmployee(request)
//        if (!response.isSuccessful) {
//            throw IllegalArgumentException(
//                response.errorBody()?.string() ?: "Failed to create employee"
//            )
//        }
//    }
//
//    suspend fun updateEmployee(id: Long, request: CreateEmployeeRequest) {
//        val response = employeeApi.updateEmployee(id, request)
//        if (!response.isSuccessful) {
//            throw IllegalArgumentException(
//                response.errorBody()?.string() ?: "Failed to update employee"
//            )
//        }
//    }
//
//    suspend fun deleteEmployee(employeeId: Long) {
//        val response = employeeApi.deleteEmployee(employeeId)
//        if (!response.isSuccessful) {
//            throw IllegalStateException("Failed to delete employee")
//        }
//    }
//
//    suspend fun getDepartments() =
//        departmentApi.getDepartments().body() ?: emptyList()
//
//    suspend fun getDesignations() =
//        designationApi.getDesignations().body() ?: emptyList()
//}


import com.fuuastisb.unistaffmanager.data.model.employee.CreateEmployeeRequest
import com.fuuastisb.unistaffmanager.data.model.employee.UpdateEmployeeRequest
import com.fuuastisb.unistaffmanager.data.remote.EmployeeApi
import com.fuuastisb.unistaffmanager.data.remote.DepartmentApi
import com.fuuastisb.unistaffmanager.data.remote.DesignationApi
import com.fuuastisb.unistaffmanager.data.model.employee.Employee
import com.fuuastisb.unistaffmanager.data.model.department.Department
import com.fuuastisb.unistaffmanager.data.model.designation.Designation
import org.json.JSONObject

class EmployeeRepository(
    private val api: EmployeeApi,
    private val departmentApi: DepartmentApi,
    private val designationApi: DesignationApi
) {

    // Helper function to extract message from JSON error response
    private fun extractErrorMessage(errorBody: String?): String {
        if (errorBody == null) return "An error occurred"

        return try {
            val json = JSONObject(errorBody)
            json.optString("message", errorBody)
        } catch (e: Exception) {
            // If it's not JSON, return as is
            errorBody
        }
    }

    suspend fun getEmployees(search: String? = null): List<Employee> {
        return api.getEmployees(search)
    }

    suspend fun createEmployee(request: CreateEmployeeRequest) {
        val response = api.createEmployee(request)
        if (!response.isSuccessful) {
            val errorBody = response.errorBody()?.string()
            val errorMessage = extractErrorMessage(errorBody)
            throw IllegalStateException(errorMessage)
        }
    }

    suspend fun updateEmployee(employeeId: String, request: UpdateEmployeeRequest) {
        val response = api.updateEmployee(employeeId, request)
        if (!response.isSuccessful) {
            val errorBody = response.errorBody()?.string()
            val errorMessage = extractErrorMessage(errorBody)
            throw IllegalStateException(errorMessage)
        }
    }

    suspend fun deleteEmployee(employeeId: String) {
        val response = api.deleteEmployee(employeeId)
        if (!response.isSuccessful) {
            val errorBody = response.errorBody()?.string()
            val errorMessage = extractErrorMessage(errorBody)
            throw IllegalStateException(errorMessage)
        }
    }

    suspend fun getDepartments(): List<Department> {
        val response = departmentApi.getDepartments()
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw IllegalStateException("Failed to load departments")
        }
    }

    suspend fun getDesignations(): List<Designation> {
        val response = designationApi.getDesignations()
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw IllegalStateException("Failed to load designations")
        }
    }
}

