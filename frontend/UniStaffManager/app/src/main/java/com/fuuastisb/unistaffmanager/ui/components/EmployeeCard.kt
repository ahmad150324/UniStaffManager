package com.fuuastisb.unistaffmanager.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.fuuastisb.unistaffmanager.data.model.employee.Employee

@Composable
fun EmployeeCard(
    employee: Employee,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = employee.employeeName ?: "Unknown",
                style = MaterialTheme.typography.titleMedium,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text("ID: ${employee.employeeId ?: "N/A"}", color = Color.Black)
            Text("Department: ${employee.departmentName ?: "N/A"}", color = Color.Black)
            Text("Designation: ${employee.designationName ?: "N/A"}", color = Color.Black)
            Text("Role: ${employee.role ?: "N/A"}", color = Color.Black)
            Text("Status: ${employee.employeeStatus ?: "N/A"}", color = Color.Black)

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, tint = Color(0xFF1976D2), contentDescription = "Edit Employee")
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, tint = Color.Red, contentDescription = "Delete Employee")
                }
            }
        }
    }
}
