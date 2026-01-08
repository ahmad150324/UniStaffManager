package com.fuuastisb.unistaffmanager.ui.hr.designations

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.fuuastisb.unistaffmanager.data.model.designation.CreateDesignationRequest
import com.fuuastisb.unistaffmanager.data.model.designation.UpdateDesignationRequest
import com.fuuastisb.unistaffmanager.ui.components.ConfirmDeleteDialog
import com.fuuastisb.unistaffmanager.ui.components.MainScaffold

@Composable
fun ManageDesignationsScreen(
    email: String,
    role: String,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit,
    viewModel: DesignationViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val state = viewModel.uiState.value
    val context = LocalContext.current
    var showDeleteDialog by remember { mutableStateOf(false) }
    var designationToDelete by remember { mutableStateOf<String?>(null) }


    if (state.showDialog) {
        DesignationDialog(
            title = if (state.selectedDesignation == null) "Add Designation" else "Update Designation",
            isEdit = state.selectedDesignation != null,
            initialId = state.selectedDesignation?.designationId ?: "",
            initialName = state.selectedDesignation?.designationName ?: "",
            initialScale = state.selectedDesignation?.scale ?: "1",
            initialStatus = state.selectedDesignation?.status ?: "Active",
            onDismiss = viewModel::closeDialog,
            onSave = { id, name, scale, status ->
                if (state.selectedDesignation == null) {
                    viewModel.createDesignation(CreateDesignationRequest(id, name, scale)) { Toast.makeText(context, it, Toast.LENGTH_SHORT).show() }
                } else {
                    viewModel.updateDesignation(state.selectedDesignation.designationId, UpdateDesignationRequest(name, scale, status)) { Toast.makeText(context, it, Toast.LENGTH_SHORT).show() }
                }
            }
        )
    }

    if (showDeleteDialog && designationToDelete != null) {
        ConfirmDeleteDialog(
            onConfirm = {
                viewModel.deleteDesignation(designationToDelete!!) {
                    Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                }
                showDeleteDialog = false
                designationToDelete = null
            },
            onDismiss = {
                showDeleteDialog = false
                designationToDelete = null
            }
        )
    }


    MainScaffold(title = "Manage Designations", email = email, role = role, onNavigate = onNavigate, onLogout = onLogout) {
        Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(16.dp)) {
            Button(onClick = viewModel::openAddDialog, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF01411C))) {
                Text("Add New Designation", color = Color.White)
            }
            LazyColumn {
                items(state.designations) { d ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), border = BorderStroke(1.dp, Color.Black), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Name: ${d.designationName}", color = Color.Black)
                            Text("Scale: ${d.scale}", color = Color.Black)
                            Text("Status: ${d.status}", color = Color.Black)
                            Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                                TextButton(onClick = { viewModel.openUpdateDialog(d) }) { Text("Update") }
                                TextButton(onClick = {
                                    designationToDelete = d.designationId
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