package com.fuuastisb.unistaffmanager.ui.hr.employees

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fuuastisb.unistaffmanager.ui.components.DatePickerField
import com.fuuastisb.unistaffmanager.ui.components.DropdownField
import com.fuuastisb.unistaffmanager.ui.components.ImagePickerField

@Composable
fun EmployeeFormDialog(
    state: EmployeeUiState,
    onDismiss: () -> Unit,
    onSubmit: () -> Unit,
    onStateChange: (EmployeeUiState.() -> EmployeeUiState) -> Unit
) {
    AlertDialog(
        onDismissRequest = {}, // ❌ disable outside click
        title = {
            Text(
                text = if (state.isEditMode) "Update Employee" else "Add Employee",
                color = Color.Black
            )
        },
        containerColor = Color.White,
        textContentColor = Color.Black,
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {

                /* =========================
                   EMPLOYEE BASIC INFO
                   ========================= */
                if (!state.isEditMode) {
                    OutlinedTextField(
                        value = state.employeeId,
                        onValueChange = { onStateChange { copy(employeeId = it) } },
                        label = { Text("Employee ID") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedLabelColor = Color(0xFF4CAF50),
                            unfocusedLabelColor = Color.Black,
                            focusedBorderColor = Color(0xFF4CAF50),
                            unfocusedBorderColor = Color.Black
                        )
                    )
                }

                OutlinedTextField(
                    value = state.employeeName,
                    onValueChange = { onStateChange { copy(employeeName = it) } },
                    label = { Text("Employee Name") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF4CAF50),
                        unfocusedLabelColor = Color.Black,
                        focusedBorderColor = Color(0xFF4CAF50),
                        unfocusedBorderColor = Color.Black
                    )
                )

                OutlinedTextField(
                    value = state.fatherName,
                    onValueChange = { onStateChange { copy(fatherName = it) } },
                    label = { Text("Father Name") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF4CAF50),
                        unfocusedLabelColor = Color.Black,
                        focusedBorderColor = Color(0xFF4CAF50),
                        unfocusedBorderColor = Color.Black
                    )
                )

                DropdownField(
                    label = "Gender",
                    options = listOf("Male", "Female"),
                    selectedValue = state.gender,
                    onValueSelected = {
                        onStateChange { copy(gender = it) }
                    },
                )

                /* =========================
                   AUTH INFO
                   ========================= */
                OutlinedTextField(
                    value = state.email,
                    onValueChange = { onStateChange { copy(email = it) } },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF4CAF50),
                        unfocusedLabelColor = Color.Black,
                        focusedBorderColor = Color(0xFF4CAF50),
                        unfocusedBorderColor = Color.Black
                    )
                )

                if (!state.isEditMode) {
                    OutlinedTextField(
                        value = state.password,
                        onValueChange = { onStateChange { copy(password = it) } },
                        label = { Text("Password") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedLabelColor = Color(0xFF4CAF50),
                            unfocusedLabelColor = Color.Black,
                            focusedBorderColor = Color(0xFF4CAF50),
                            unfocusedBorderColor = Color.Black
                        )
                    )
                }

                /* =========================
                   ROLE & STATUS
                   ========================= */
                DropdownField(
                    label = "Role",
                    options = listOf(
                        "Employee",
                        "HOD",
                        "IC",
                        "VC",
                        "Registrar",
                        "Director"
                    ),
                    selectedValue = state.role,
                    onValueSelected = {
                        onStateChange { copy(role = it) }
                    }
                )

                DropdownField(
                    label = "Employee Status",
                    options = listOf("Active", "On Leave", "Retired"),
                    selectedValue = state.employeeStatus,
                    onValueSelected = {
                        onStateChange { copy(employeeStatus = it) }
                    }
                )

                /* =========================
                   DEPARTMENT
                   ========================= */
//                DropdownField(
//                    label = "Department",
//                    options = state.departments.map { it.departmentName },
//                    selectedValue = state.selectedDepartment?.departmentName,
//                    onValueSelected = { name ->
//                        val dept = state.departments.first {
//                            it.departmentName == name
//                        }
//                        onStateChange { copy(selectedDepartment = dept) }
//                    }
//                )
                val selectedDepartment = state.departments
                    .firstOrNull { it.departmentId == state.selectedDepartmentId }

                DropdownField(
                    label = "Department",
                    options = state.departments.map { it.departmentName },
                    selectedValue = selectedDepartment?.departmentName,
                    onValueSelected = { name ->
                        val dept = state.departments.first { it.departmentName == name }
                        onStateChange {
                            copy(selectedDepartmentId = dept.departmentId)
                        }
                    }
                )


                /* =========================
                   DESIGNATION + SCALE
                   ========================= */
//                DropdownField(
//                    label = "Designation",
//                    options = state.designations.map { it.designationName },
//                    selectedValue = state.selectedDesignation?.designationName,
//                    onValueSelected = { name ->
//                        val des = state.designations.first {
//                            it.designationName == name
//                        }
//                        onStateChange { copy(selectedDesignation = des) }
//                    }
//                )
                val selectedDesignation = state.designations
                    .firstOrNull { it.designationId == state.selectedDesignationId }

                DropdownField(
                    label = "Designation",
                    options = state.designations.map { it.designationName },
                    selectedValue = selectedDesignation?.designationName,
                    onValueSelected = { name ->
                        val des = state.designations.first { it.designationName == name }
                        onStateChange {
                            copy(selectedDesignationId = des.designationId)
                        }
                    }
                )


//                OutlinedTextField(
//                    value = state.selectedDesignation?.scale ?: "",
//                    onValueChange = {},
//                    enabled = false,
//                    label = { Text("Scale") },
//                    modifier = Modifier.fillMaxWidth(),
//                    colors = OutlinedTextFieldDefaults.colors(
//                        disabledTextColor = Color.Black,
//                        disabledLabelColor = Color.Black,
//                        disabledBorderColor = Color.Gray
//                    )
//                )
//                OutlinedTextField(
//                    value = selectedDesignation?.scale ?: "",
//                    onValueChange = {},
//                    enabled = false,
//                    label = { Text("Scale") },
//                    modifier = Modifier.fillMaxWidth(),
//                    colors = OutlinedTextFieldDefaults.colors(
//                        disabledTextColor = Color.Black,
//                        disabledLabelColor = Color.Black,
//                        disabledBorderColor = Color.Gray
//                    )
//                )
                OutlinedTextField(
                    value = selectedDesignation?.scale ?: "",
                    onValueChange = {},
                    readOnly = true,   // ✅ instead of enabled = false
                    label = { Text("Scale") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedBorderColor = Color.Black,
                        unfocusedBorderColor = Color.Black,
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.Black,
                        cursorColor = Color.Black
                    )
                )



                /* =========================
                   PERSONAL INFO
                   ========================= */
                OutlinedTextField(
                    value = state.cnic,
                    onValueChange = { onStateChange { copy(cnic = it) } },
                    label = { Text("CNIC") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF4CAF50),
                        unfocusedLabelColor = Color.Black,
                        focusedBorderColor = Color(0xFF4CAF50),
                        unfocusedBorderColor = Color.Black
                    )
                )
                Text(
                    text = "Format: xxxxx-xxxxxxx-x",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                )

                OutlinedTextField(
                    value = state.mobileNumber,
                    onValueChange = { onStateChange { copy(mobileNumber = it) } },
                    label = { Text("Mobile Number") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF4CAF50),
                        unfocusedLabelColor = Color.Black,
                        focusedBorderColor = Color(0xFF4CAF50),
                        unfocusedBorderColor = Color.Black
                    )
                )

                OutlinedTextField(
                    value = state.address,
                    onValueChange = { onStateChange { copy(address = it) } },
                    label = { Text("Address") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF4CAF50),
                        unfocusedLabelColor = Color.Black,
                        focusedBorderColor = Color(0xFF4CAF50),
                        unfocusedBorderColor = Color.Black
                    )
                )

                OutlinedTextField(
                    value = state.domicile,
                    onValueChange = { onStateChange { copy(domicile = it) } },
                    label = { Text("Domicile") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF4CAF50),
                        unfocusedLabelColor = Color.Black,
                        focusedBorderColor = Color(0xFF4CAF50),
                        unfocusedBorderColor = Color.Black
                    )
                )

                /* =========================
                   DATES (CALENDAR)
                   ========================= */
//                DatePickerField(
//                    label = "Date of Birth",
//                    selectedDate = state.dateOfBirth
//                ) {
//                    onStateChange { copy(dateOfBirth = it) }
//                }
//
//                DatePickerField(
//                    label = "Date of Joining",
//                    selectedDate = state.dateOfJoining
//                ) {
//                    onStateChange { copy(dateOfJoining = it) }
//                }
//
//                DatePickerField(
//                    label = "Date of Leaving",
//                    selectedDate = state.dateOfLeaving
//                ) {
//                    onStateChange { copy(dateOfLeaving = it) }
//                }
//
//                DatePickerField(
//                    label = "Retirement Date",
//                    selectedDate = state.retirementDate
//                ) {
//                    onStateChange { copy(retirementDate = it) }
//                }
                DatePickerField(
                    label = "Date of Birth",
                    value = state.dateOfBirth,
                    onDateSelected = { selectedDate ->
                        onStateChange { copy(dateOfBirth = selectedDate) }
                    }
                )

                DatePickerField(
                    label = "Date of Joining",
                    value = state.dateOfJoining,
                    onDateSelected = { selectedDate ->
                        onStateChange { copy(dateOfJoining = selectedDate) }
                    }
                )

                DatePickerField(
                    label = "Date of Leaving",
                    value = state.dateOfLeaving,
                    onDateSelected = { selectedDate ->
                        onStateChange { copy(dateOfLeaving = selectedDate) }
                    }
                )

                DatePickerField(
                    label = "Retirement Date",
                    value = state.retirementDate,
                    onDateSelected = { selectedDate ->
                        onStateChange { copy(retirementDate = selectedDate) }
                    }
                )

                /* =========================
                   EXPERIENCE / ACADEMIC
                   ========================= */
                OutlinedTextField(
                    value = state.qualification,
                    onValueChange = { onStateChange { copy(qualification = it) } },
                    label = { Text("Qualification") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF4CAF50),
                        unfocusedLabelColor = Color.Black,
                        focusedBorderColor = Color(0xFF4CAF50),
                        unfocusedBorderColor = Color.Black
                    )
                )

                OutlinedTextField(
                    value = state.experience,
                    onValueChange = { onStateChange { copy(experience = it) } },
                    label = { Text("Experience") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF4CAF50),
                        unfocusedLabelColor = Color.Black,
                        focusedBorderColor = Color(0xFF4CAF50),
                        unfocusedBorderColor = Color.Black
                    )
                )

                /* =========================
                   PROFILE IMAGE
                   ========================= */
                ImagePickerField(
                    imageUri = state.profileImageUri,
                    enabled = true,
                    onImagePicked = { uri ->
                        onStateChange {
                            copy(profileImageUri = uri)
                        }
                    }
                )
                if (state.profileImageUri != null) {
                    Text(
                        text = "Image selected",
                        fontSize = 12.sp,
                        color = Color.Black
                    )
                }


                /* =========================
                   ERROR MESSAGE
                   ========================= */
                if (state.formError != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = state.formError,
                        color = Color.Red
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onSubmit,
                enabled = !state.isSubmitting
            ) {
                Text(if (state.isEditMode) "Update" else "Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

//fun EmployeeFormDialog(
//    state: EmployeeUiState,
//    onStateChange: (EmployeeUiState.() -> EmployeeUiState) -> Unit,
//    onSubmit: () -> Unit,
//    onCancel: () -> Unit
//) {
//    AlertDialog(
//        onDismissRequest = {}, // ❌ prevent dismiss on outside click
//        containerColor = Color.White,
//        title = {
//            Text(
//                text = if (state.isEditMode) "Update Employee" else "Add Employee",
//                color = Color.Black
//            )
//        },
//        text = {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .verticalScroll(rememberScrollState())
//                    .background(Color.White)
//            ) {
//
//                /* ================= EMPLOYEE ID ================= */
//                if (!state.isEditMode) {
//                    textField(
//                        label = "Employee ID",
//                        value = state.employeeId
//                    ) {
//                        onStateChange { copy(employeeId = it) }
//                    }
//                }
//
//                textField("Employee Name", state.employeeName) {
//                    onStateChange { copy(employeeName = it) }
//                }
//
//                textField("Father Name", state.fatherName) {
//                    onStateChange { copy(fatherName = it) }
//                }
//
//                /* ================= GENDER ================= */
//                DropdownField(
//                    label = "Gender",
//                    options = listOf("Male", "Female"),
//                    selectedValue = state.gender,
//                    onValueSelected = {
//                        onStateChange { copy(gender = it) }
//                    }
//                )
//
//                /* ================= EMAIL ================= */
//                textField("Email", state.email) {
//                    onStateChange { copy(email = it) }
//                }
//
//                /* ================= PASSWORD ================= */
//                if (!state.isEditMode) {
//                    OutlinedTextField(
//                        value = state.password,
//                        onValueChange = {
//                            onStateChange { copy(password = it) }
//                        },
//                        label = { Text("Password", color = Color.Black) },
//                        visualTransformation = PasswordVisualTransformation(),
//                        modifier = Modifier.fillMaxWidth(),
//                        colors = blackOutlinedColors()
//                    )
//                    Spacer(Modifier.height(8.dp))
//                }
//
//                /* ================= ROLE ================= */
//                DropdownField(
//                    label = "Role",
//                    options = listOf(
//                        "Employee",
//                        "HOD",
//                        "IC",
//                        "VC",
//                        "Registrar",
//                        "Director Accounts",
//                        "Director HR"
//                    ),
//                    selectedValue = state.role,
//                    onValueSelected = {
//                        onStateChange { copy(role = it) }
//                    }
//                )
//
//                /* ================= EMPLOYEE STATUS ================= */
//                DropdownField(
//                    label = "Employee Status",
//                    options = listOf("Active", "On Leave", "Retired"),
//                    selectedValue = state.employeeStatus,
//                    onValueSelected = {
//                        onStateChange { copy(employeeStatus = it) }
//                    }
//                )
//
//                /* ================= DEPARTMENT ================= */
//                DropdownField(
//                    label = "Department",
//                    options = state.departments.map { it.departmentName },
//                    selectedValue = state.selectedDepartment?.departmentName,
//                    onValueSelected = { name ->
//                        val dept = state.departments.firstOrNull {
//                            it.departmentName == name
//                        }
//                        onStateChange { copy(selectedDepartment = dept) }
//                    }
//                )
//
//                /* ================= DESIGNATION ================= */
//                DropdownField(
//                    label = "Designation",
//                    options = state.designations.map { it.designationName },
//                    selectedValue = state.selectedDesignation?.designationName,
//                    onValueSelected = { name ->
//                        val desig = state.designations.firstOrNull {
//                            it.designationName == name
//                        }
//                        onStateChange { copy(selectedDesignation = desig) }
//                    }
//                )
//
//                /* ================= SCALE (READ ONLY) ================= */
//                textField(
//                    label = "Scale",
//                    value = state.selectedDesignation?.scale ?: "",
//                    enabled = false
//                ) {}
//
//                /* ================= CNIC ================= */
//                textField("CNIC", state.cnic) {
//                    onStateChange { copy(cnic = it) }
//                }
//
//                Text(
//                    text = "Format: xxxxx-xxxxxxx-x",
//                    fontSize = 12.sp,
//                    color = Color.Gray
//                )
//
//                textField("Mobile Number", state.mobileNumber) {
//                    onStateChange { copy(mobileNumber = it) }
//                }
//
//                textField("Address", state.address) {
//                    onStateChange { copy(address = it) }
//                }
//
//                textField("Domicile", state.domicile) {
//                    onStateChange { copy(domicile = it) }
//                }
//
//                /* ================= DATES ================= */
//                DatePickerField("Date of Birth", state.dateOfBirth) {
//                    onStateChange { copy(dateOfBirth = it) }
//                }
//
//                DatePickerField("Date of Joining", state.dateOfJoining) {
//                    onStateChange { copy(dateOfJoining = it) }
//                }
//
//                DatePickerField("Date of Leaving", state.dateOfLeaving) {
//                    onStateChange { copy(dateOfLeaving = it) }
//                }
//
//                DatePickerField("Retirement Date", state.retirementDate) {
//                    onStateChange { copy(retirementDate = it) }
//                }
//
//                /* ================= ACADEMIC ================= */
//                textField("Qualification", state.qualification) {
//                    onStateChange { copy(qualification = it) }
//                }
//
//                textField("Experience", state.experience) {
//                    onStateChange { copy(experience = it) }
//                }
//
//                /* ================= ERROR ================= */
//                if (state.formError != null) {
//                    Text(
//                        text = state.formError,
//                        color = MaterialTheme.colorScheme.error
//                    )
//                }
//            }
//        },
//        confirmButton = {
//            Button(
//                onClick = onSubmit,
//                enabled = !state.isSubmitting,
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = Color(0xFF1B5E20),
//                    contentColor = Color.White
//                )
//            ) {
//                Text(if (state.isEditMode) "Update" else "Save")
//            }
//        },
//        dismissButton = {
//            TextButton(onClick = onCancel) {
//                Text("Cancel", color = Color.Red)
//            }
//        }
//    )
//}
//
///* ================= COMMON TEXT FIELD ================= */
//@Composable
//private fun textField(
//    label: String,
//    value: String,
//    enabled: Boolean = true,
//    onChange: (String) -> Unit
//) {
//    OutlinedTextField(
//        value = value,
//        onValueChange = onChange,
//        label = { Text(label, color = Color.Black) },
//        modifier = Modifier.fillMaxWidth(),
//        enabled = enabled,
//        colors = blackOutlinedColors()
//    )
//    Spacer(Modifier.height(8.dp))
//}
//
//@Composable
//fun blackOutlinedColors() = OutlinedTextFieldDefaults.colors(
//    focusedTextColor = Color.Black,
//    unfocusedTextColor = Color.Black,
//    focusedBorderColor = Color.Black,
//    unfocusedBorderColor = Color.Black,
//    focusedLabelColor = Color.Black,
//    unfocusedLabelColor = Color.Black,
//    cursorColor = Color.Black
//)

