package com.fuuastisb.unistaffmanager.ui.hr.deparments

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.fuuastisb.unistaffmanager.data.model.department.CreateDepartmentRequest
import com.fuuastisb.unistaffmanager.data.model.department.UpdateDepartmentRequest
import com.fuuastisb.unistaffmanager.ui.components.ConfirmDeleteDialog
import com.fuuastisb.unistaffmanager.ui.components.MainScaffold


@Composable
fun ManageDepartmentsScreen(
    email: String, // Pass from NavGraph
    role: String,  // Pass from NavGraph
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit,
    viewModel: DepartmentViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val state = viewModel.uiState.value
    val context = androidx.compose.ui.platform.LocalContext.current
    var showDeleteDialog by remember { mutableStateOf(false) }
    var departmentToDelete by remember { mutableStateOf<Int?>(null) }


    if (state.showDialog) {
        DepartmentDialog(
            title = if (state.selectedDepartment == null)
                "Add Department"
            else
                "Update Department",
            initialName = state.selectedDepartment?.departmentName ?: "",
            initialType = state.selectedDepartment?.departmentType ?: "Academic",
            initialStatus = state.selectedDepartment?.status ?: "Active",
            onDismiss = viewModel::closeDialog,
            onSave = { name, type, status ->
                if (state.selectedDepartment == null) {
                    viewModel.createDepartment(
                        CreateDepartmentRequest(name, type)
                    ) {
                        android.widget.Toast.makeText(context, it, android.widget.Toast.LENGTH_SHORT).show()
                    }
                } else {
                    viewModel.updateDepartment(
                        state.selectedDepartment.departmentId,
                        UpdateDepartmentRequest(name, type, status)
                    ) {
                        android.widget.Toast.makeText(context, it, android.widget.Toast.LENGTH_SHORT).show()
                    }
                }
            }
        )
    }

    if (showDeleteDialog && departmentToDelete != null) {
        ConfirmDeleteDialog(
            onConfirm = {
                viewModel.deleteDepartment(departmentToDelete!!) {
                    android.widget.Toast.makeText(context, it, android.widget.Toast.LENGTH_SHORT).show()
                }
                showDeleteDialog = false
                departmentToDelete = null
            },
            onDismiss = {
                showDeleteDialog = false
                departmentToDelete = null
            }
        )
    }


    MainScaffold(
        title = "Manage Departments",
        email = email,
        role = role,
        onNavigate = onNavigate,
        onLogout = onLogout
    ){
        Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(16.dp)) {
            Button(
                onClick = viewModel::openAddDialog,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF01411C))
            ) {
                Text("Add New Department", color = Color.White)
            }

            LazyColumn {
                items(state.departments) { dept ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        border = BorderStroke(1.dp, Color.Black),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Name: ${dept.departmentName}", color = Color.Black)
                            Text("Type: ${dept.departmentType}", color = Color.Black)
                            Text("Status: ${dept.status}", color = Color.Black)

                            Row(
                                horizontalArrangement = Arrangement.End,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                TextButton(onClick = {
                                    viewModel.openUpdateDialog(dept)
                                }) {
                                    Text("Update")
                                }
                                TextButton(onClick = {
                                    departmentToDelete = dept.departmentId
                                    showDeleteDialog = true
                                }) {
                                    Text("Delete", color = Color.Red)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
