package com.fuuastisb.unistaffmanager.ui.hr.employees

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.fuuastisb.unistaffmanager.ui.components.EmployeeCard
import com.fuuastisb.unistaffmanager.ui.components.MainScaffold
import com.fuuastisb.unistaffmanager.ui.navigation.Routes

@Composable
fun ManageEmployeesScreen(
    navController: NavController,
    viewModel: EmployeeViewModel,
    email: String,
    role: String
) {
    val state = viewModel.uiState.value
    var deleteEmployeeId by remember { mutableStateOf<String?>(null) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadEmployees()
    }

    MainScaffold(
        title = "Manage Employees",
        email = email,
        role = role,
        onNavigate = { route ->
            navController.navigate(route) {
                launchSingleTop = true
                restoreState = true
            }
        },
        onLogout = {
            navController.navigate(Routes.LOGIN) {
                popUpTo(0) { inclusive = true }
            }
        }
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // Search Bar
            OutlinedTextField(
                value = state.searchQuery,
                onValueChange = { viewModel.onSearchChange(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search by ID, Name or Department") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF01411C),
                    unfocusedBorderColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray,
                    focusedLabelColor = Color(0xFF4CAF50),
                    unfocusedLabelColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Add Employee Button
            Button(
                onClick = { viewModel.openAddForm() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF01411C)
                )
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Add Employee", color = Color.White)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Loading Indicator
            if (state.isLoadingList) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .wrapContentSize()
                ) {
                    CircularProgressIndicator(color = Color(0xFF4CAF50))
                }
            } else {
                // Employee List (One card per row)
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(state.employees) { employee ->
                        EmployeeCard(
                            employee = employee,
                            onEdit = { viewModel.openEditForm(employee) },
                            onDelete = {
                                deleteEmployeeId = employee.employeeId
                                showDeleteDialog = true
                            }
                        )
                    }
                }
            }
        }
    }

    // Loading indicator for form data
    if (state.isLoadingForm) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Loading...") },
            text = { Text("Loading employee data, please wait...") },
            confirmButton = {}
        )
    }

    // Employee Form Dialog
    if (state.showForm) {
        EmployeeFormDialog(
            state = state,
            onDismiss = { viewModel.closeForm() },
            onSubmit = {
                viewModel.submit(onSuccess = {
                    // Success handled in ViewModel
                })
            },
            onStateChange = { update ->
                viewModel.updateField(update)
            }
        )
    }

    // Delete Confirmation Dialog
    if (showDeleteDialog && deleteEmployeeId != null) {
        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
                deleteEmployeeId = null
            },
            title = { Text("Delete Employee") },
            text = { Text("Are you sure you want to delete this employee? This action cannot be undone.") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteEmployee(deleteEmployeeId!!, onSuccess = {
                            showDeleteDialog = false
                            deleteEmployeeId = null
                        })
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = {
                        showDeleteDialog = false
                        deleteEmployeeId = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}
