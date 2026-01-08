package com.fuuastisb.unistaffmanager.ui.auth.changepassword

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fuuastisb.unistaffmanager.R

@Composable
fun ChangePasswordScreen(
    email: String,
    onSuccess: () -> Unit,
    viewModel: ChangePasswordViewModel = viewModel()
) {
    val state = viewModel.uiState.value
    val context = LocalContext.current

    LaunchedEffect(state.success) {
        if (state.success) {
            Toast.makeText(
                context,
                "Password changed successfully",
                Toast.LENGTH_SHORT
            ).show()
            onSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(R.drawable.uni_logo),
            contentDescription = null,
            modifier = Modifier.size(120.dp)
        )

        Spacer(Modifier.height(16.dp))
        Text("Change Password", style = MaterialTheme.typography.headlineMedium, color = Color.Black)

        Spacer(Modifier.height(24.dp))

        PasswordField(
            "Old Password",
            state.oldPassword,
            state.showOld,
            viewModel::toggleOld,
            viewModel::onOldChange
        )

        PasswordField(
            "New Password",
            state.newPassword,
            state.showNew,
            viewModel::toggleNew,
            viewModel::onNewChange
        )

        PasswordField(
            "Confirm Password",
            state.confirmPassword,
            state.showConfirm,
            viewModel::toggleConfirm,
            viewModel::onConfirmChange
        )

        state.error?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = Color.Red)
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { viewModel.submit(email) },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF01411C))
        ) {
            Text("Change Password", color = Color.White)
        }
    }
}

@Composable
private fun PasswordField(
    label: String,
    value: String,
    visible: Boolean,
    onToggle: () -> Unit,
    onChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        textStyle = LocalTextStyle.current.copy(color = Color.Black),
        visualTransformation =
            if (visible) VisualTransformation.None
            else PasswordVisualTransformation(),
        trailingIcon = {
            Icon(
                painter = painterResource(
                    if (visible) R.drawable.password_show
                    else R.drawable.password_hide
                ),
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onToggle() }
            )
        },
        modifier = Modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF01411C), // Color when the field is focused
            unfocusedBorderColor = Color.Gray, // Color when the field is unfocused
            cursorColor = Color.Black,
            focusedLabelColor = Color(0xFF01411C),   // Color when focused
            unfocusedLabelColor = Color.Black // Color when unfocused
        )
    )
}
