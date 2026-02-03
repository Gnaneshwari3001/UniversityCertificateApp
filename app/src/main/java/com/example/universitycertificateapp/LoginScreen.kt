package com.example.universitycertificateapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onGoToSignup: () -> Unit,
    onForgotPassword: () -> Unit,
    onAdminLogin: () -> Unit
) {
    val context = LocalContext.current

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    var errorMsg by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Student Login", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = if (showPassword)
                androidx.compose.ui.text.input.VisualTransformation.None
            else PasswordVisualTransformation(),
            trailingIcon = {
                TextButton(onClick = { showPassword = !showPassword }) {
                    Text(if (showPassword) "Hide" else "Show")
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (errorMsg.isNotEmpty()) {
            Text(text = errorMsg, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.height(10.dp))
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val enteredEmail = email.trim()
                val enteredPassword = password.trim()

                when {
                    enteredEmail.isBlank() || enteredPassword.isBlank() -> {
                        errorMsg = "Please enter email and password"
                    }

                    !AppPrefs.validateStudentLogin(context, enteredEmail, enteredPassword) -> {
                        errorMsg = "Invalid email or password"
                    }

                    !AppPrefs.isStudentVerified(context, enteredEmail) -> {
                        errorMsg = "Please verify your account first"
                    }

                    else -> {
                        errorMsg = ""
                        AppPrefs.loginStudent(context, enteredEmail)
                        onLoginSuccess()
                    }
                }
            }
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(10.dp))

        TextButton(onClick = onGoToSignup) {
            Text("New Student? Create account")
        }

        TextButton(onClick = onForgotPassword) {
            Text("Forgot Password?")
        }

        Divider(modifier = Modifier.padding(vertical = 10.dp))

        TextButton(onClick = onAdminLogin) {
            Text("Admin Login")
        }
    }
}
