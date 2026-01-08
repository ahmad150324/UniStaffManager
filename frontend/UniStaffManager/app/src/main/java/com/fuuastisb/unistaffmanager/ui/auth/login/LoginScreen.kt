package com.fuuastisb.unistaffmanager.ui.auth.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fuuastisb.unistaffmanager.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onForgotPasswordClick: () -> Unit,
    onLoginSuccess: (String, String) -> Unit,
    viewModel: LoginViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val state = viewModel.uiState

    LaunchedEffect(state.role) {
        if (state.role != null) {
            onLoginSuccess(state.email, state.role!!)
        }
    }



    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White) // Force white background
            .imePadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // App Icon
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
                color = Color.Black,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Email Field
            OutlinedTextField(
                value = state.email,
                textStyle = LocalTextStyle.current.copy(color = Color.Black),
                onValueChange = viewModel::onEmailChanged,
                label = { Text("Email") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF01411C), // Color when the field is focused
                    unfocusedBorderColor = Color.Gray, // Color when the field is unfocused
                    cursorColor = Color.Black,
                    focusedLabelColor = Color(0xFF01411C),   // Color when focused
                    unfocusedLabelColor = Color.Black // Color when unfocused
                )
            )
            if (state.emailError != null) {
                Text(
                    text = state.emailError,
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Password Field
            OutlinedTextField(
                value = state.password,
                onValueChange = viewModel::onPasswordChanged,
                label = { Text("Password") },
                textStyle = LocalTextStyle.current.copy(color = Color.Black),
                singleLine = true,
                visualTransformation = if (state.isPasswordVisible)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),
                trailingIcon = {
                    val icon = if (state.isPasswordVisible)
                        R.drawable.password_show
                    else
                        R.drawable.password_hide

                    Icon(
                        painter = painterResource(id = icon),
                        contentDescription = "Toggle password",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable {
                            viewModel.togglePasswordVisibility()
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

            Spacer(modifier = Modifier.height(8.dp))

            // Forgot Password
            Text(
                text = "Forgot Password?",
                textDecoration = TextDecoration.Underline,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .align(Alignment.End)
                    .clickable {
                        onForgotPasswordClick()
                    }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Login Button
            Button(onClick = {viewModel.login()},
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.run {
                    buttonColors(
                                containerColor = Color(0xFF01411C),
                                contentColor = Color.White
                            )
                }
            ) {
                Text("Login")
            }

            // Error Message
            state.generalError?.let {
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = it, color = Color.Red)
            }
        }
    }
}
