package com.example.universitycertificateapp

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun SignupScreen(
    onSignupSuccess: (String, String) -> Unit
) {
    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var rollNo by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var showPassword by remember { mutableStateOf(false) }
    var showConfirmPassword by remember { mutableStateOf(false) }

    var errorMsg by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Student Signup", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(18.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = rollNo,
            onValueChange = { rollNo = it },
            label = { Text("Roll Number") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = if (showPassword)
                androidx.compose.ui.text.input.VisualTransformation.None
            else PasswordVisualTransformation(),
            trailingIcon = {
                TextButton(onClick = { showPassword = !showPassword }) {
                    Text(if (showPassword) "Hide" else "Show")
                }
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Confirm Password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = if (showConfirmPassword)
                androidx.compose.ui.text.input.VisualTransformation.None
            else PasswordVisualTransformation(),
            trailingIcon = {
                TextButton(onClick = { showConfirmPassword = !showConfirmPassword }) {
                    Text(if (showConfirmPassword) "Hide" else "Show")
                }
            }
        )

        Spacer(modifier = Modifier.height(14.dp))

        if (errorMsg.isNotEmpty()) {
            Text(errorMsg, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.height(10.dp))
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val enteredName = name.trim()
                val enteredRoll = rollNo.trim()
                val enteredEmail = email.trim()
                val enteredPassword = password.trim()
                val enteredConfirm = confirmPassword.trim()

                when {
                    enteredName.isBlank() || enteredRoll.isBlank() || enteredEmail.isBlank() ||
                            enteredPassword.isBlank() || enteredConfirm.isBlank() -> {
                        errorMsg = "Please fill all fields"
                    }

                    !enteredEmail.contains("@") -> {
                        errorMsg = "Enter valid email"
                    }

                    enteredPassword.length < 6 -> {
                        errorMsg = "Password must be at least 6 characters"
                    }

                    enteredPassword != enteredConfirm -> {
                        errorMsg = "Passwords do not match"
                    }

                    else -> {
                        errorMsg = ""

                        val ok = AppPrefs.registerStudent(
                            context,
                            StudentModel(
                                name = enteredName,
                                rollNo = enteredRoll,
                                email = enteredEmail,
                                password = enteredPassword,
                                isVerified = false
                            )
                        )

                        if (!ok) {
                            errorMsg = "Email already registered!"
                        } else {
                            // ✅ Generate OTP (demo)
                            val otp = AppPrefs.generateOtp(context, enteredEmail)

                            Toast.makeText(context, "OTP Generated ✅", Toast.LENGTH_SHORT).show()

                            // ✅ Navigate to OTP screen
                            onSignupSuccess(enteredEmail, otp)
                        }
                    }
                }
            }
        ) {
            Text("Register")
        }
    }
}
