package com.fuuastisb.unistaffmanager.ui.auth.resetpassword


import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fuuastisb.unistaffmanager.R


@Composable
fun ResetPasswordScreen(
    email: String,
    onResetSuccess: () -> Unit,
    viewModel: ResetPasswordViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val state = viewModel.uiState.value
    val context = LocalContext.current

    // Success handling
    LaunchedEffect(state.resetSuccess) {
        if (state.resetSuccess) {
            Toast.makeText(
                context,
                "Password reset successful",
                Toast.LENGTH_SHORT
            ).show()
            onResetSuccess()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(androidx.compose.ui.graphics.Color.White) // Force white background
            .imePadding()
        ){Column(
        modifier = Modifier
            .fillMaxWidth()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
            .align(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally
        ){
        Image(
            painter = painterResource(id = R.drawable.uni_logo),
            contentDescription = "App Icon",
            modifier = Modifier
                .size(150.dp)
                .padding(bottom = 24.dp)
        )

        Text(
            text = "UniStaff Manager",
            style = MaterialTheme.typography.headlineMedium,
            color = androidx.compose.ui.graphics.Color.Black,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Text("Reset Password",
            color = androidx.compose.ui.graphics.Color.Black)

        Spacer(modifier = Modifier.height(15.dp))

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = state.newPassword,
            onValueChange = viewModel::onNewPasswordChange,
            label = { Text("New Password") },
            textStyle = LocalTextStyle.current.copy(color = Color.Black),
            singleLine = true,
            visualTransformation =
                if (state.isNewPasswordVisible)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),
            trailingIcon = {
                val icon = if (state.isNewPasswordVisible)
                    R.drawable.password_show
                else
                    R.drawable.password_hide

                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = "Toggle password",
                    modifier = Modifier
                        .size(24.dp)
                        .clickable {
                            viewModel.toggleNewPasswordVisibility()
                        },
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

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = state.confirmPassword,
            onValueChange = viewModel::onConfirmPasswordChange,
            label = { Text("Confirm New Password") },
            textStyle = LocalTextStyle.current.copy(color = Color.Black),
            singleLine = true,
            visualTransformation =
                if (state.isConfirmPasswordVisible)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),
            trailingIcon = {
                val icon = if (state.isConfirmPasswordVisible)
                    R.drawable.password_show
                else
                    R.drawable.password_hide

                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = "Toggle password",
                    modifier = Modifier
                        .size(24.dp)
                        .clickable {
                            viewModel.toggleConfirmPasswordVisibility()
                        },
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

        state.passwordError?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(it, color = androidx.compose.ui.graphics.Color.Red)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {viewModel.reset(email)},
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.run {
                buttonColors(
                    containerColor = Color(0xFF01411C),
                    contentColor = androidx.compose.ui.graphics.Color.White
                )
            }
        ) {
            Text("Reset Password")
        }

        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ResetPasswordPreview(){
    ResetPasswordScreen("dar@gmail.com", {})
}
