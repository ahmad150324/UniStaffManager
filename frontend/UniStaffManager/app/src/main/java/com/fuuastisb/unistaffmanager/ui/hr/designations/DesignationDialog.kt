package com.fuuastisb.unistaffmanager.ui.hr.designations

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fuuastisb.unistaffmanager.ui.components.DropdownField

@Composable
fun DesignationDialog(
    title: String,
    initialId: String = "",
    initialName: String = "",
    initialScale: String = "1",
    initialStatus: String = "Active",
    isEdit: Boolean = false,
    onDismiss: () -> Unit,
    onSave: (String, String, String, String) -> Unit
) {
    var id by remember { mutableStateOf(initialId) }
    var name by remember { mutableStateOf(initialName) }
    var scale by remember { mutableStateOf(initialScale) }
    var status by remember { mutableStateOf(initialStatus) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column {
                if (!isEdit) {
                    OutlinedTextField(value = id, onValueChange = { id = it }, label = { Text("Designation ID") })
                    Spacer(Modifier.height(8.dp))
                }
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Designation Name") })
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = scale, onValueChange = { scale = it }, label = { Text("Scale (1-22)") })
                if (isEdit) {
                    Spacer(Modifier.height(8.dp))
                    DropdownField(label = "Status", selectedValue = status, options = listOf("Active", "Closed")) { status = it }
                }
            }
        },
        confirmButton = { Button(onClick = { onSave(id, name, scale, status) }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}