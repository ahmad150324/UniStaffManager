package com.fuuastisb.unistaffmanager.ui.auth.forgotpassword

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.fuuastisb.unistaffmanager.R

@Composable
fun ForgotPasswordScreen(
    onReturnToLogin: () -> Unit,
    onNavigateToReset: (String) -> Unit,
    viewModel: ForgotPasswordViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val state = viewModel.uiState.value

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

            Text("Forgot Password",
                color = Color.Black)

            Spacer(modifier = Modifier.height(15.dp))

            // Email field
            OutlinedTextField(
                value = state.email,
                onValueChange = viewModel::onEmailChange,
                textStyle = LocalTextStyle.current.copy(color = Color.Black),
                label = { Text("Email") },
                isError = !state.isEmailValid,
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF01411C), // Color when the field is focused
                        unfocusedBorderColor = Color.Gray, // Color when the field is unfocused
                        cursorColor = Color.Black,
                        focusedLabelColor = Color(0xFF01411C),   // Color when focused
                        unfocusedLabelColor = Color.Black // Color when unfocused
                )
            )

            if (!state.isEmailValid) {
                Text(
                    text = state.emailError ?: "Enter a valid email",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // OTP field
            if (state.showOtpField) {
                OutlinedTextField(
                    value = state.otp,
                    onValueChange = viewModel::onOtpChange,
                    textStyle = LocalTextStyle.current.copy(color = Color.Black),
                    label = { Text("OTP") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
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
            }
            state.otpError?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }
            TextButton(onClick = onReturnToLogin) {
                Text("Return to Login")
            }

            // Button
            Button(
                onClick = {
                    if (!state.otpSent) {
                        viewModel.sendOtp()
                    } else {
                        viewModel.confirmOtp()
                    }
                },
                enabled = state.isEmailValid,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.run {
                    buttonColors(
                        containerColor = Color(0xFF01411C),
                        contentColor = Color.White
                    )
                }
            ) {
                Text(
                    if (!state.showOtpField) "Send OTP" else "Confirm"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Timer / Resend
            if (state.otpSent && !state.showResendOtp) {
                Text("Resend OTP in ${state.timerSeconds}s")
            }

            if (state.showResendOtp) {
                TextButton(onClick = viewModel::resendOtp) {
                    Text("Resend OTP")
                }
            }

            LaunchedEffect(state.navigateToReset) {
                if (state.navigateToReset) {
                    onNavigateToReset(state.email)
                }
            }


            // Message
            state.infoMessage?.let {
                Spacer(modifier = Modifier.height(16.dp))
                Text(it, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
