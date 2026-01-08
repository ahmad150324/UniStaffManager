package com.fuuastisb.unistaffmanager.ui.hr.deparments

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fuuastisb.unistaffmanager.ui.components.DropdownField

@Composable
fun DepartmentDialog(
    title: String,
    initialName: String = "",
    initialType: String = "Academic",
    initialStatus: String = "Active",
    onDismiss: () -> Unit,
    onSave: (String, String, String) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var type by remember { mutableStateOf(initialType) }
    var status by remember { mutableStateOf(initialStatus) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Department Name") }
                )

                Spacer(Modifier.height(8.dp))

                DropdownField(
                    label = "Department Type",
                    selectedValue = type,
                    options = listOf("Academic", "Administrative")
                ) {
                    type = it
                }

                Spacer(Modifier.height(8.dp))

                DropdownField(
                    label = "Status",
                    selectedValue = status,
                    options = listOf("Active", "Closed")
                ) {
                    status = it
                }
            }
        },
        confirmButton = {
            Button(onClick = { onSave(name, type, status) }) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

