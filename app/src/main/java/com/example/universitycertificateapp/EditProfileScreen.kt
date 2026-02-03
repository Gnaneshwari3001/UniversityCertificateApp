package com.example.universitycertificateapp

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun EditProfileScreen(onBack: () -> Unit) {

    val context = LocalContext.current
    val currentEmail = AppPrefs.getCurrentUserEmail(context)

    val student = AppPrefs.getStudents(context)
        .find { it.email.equals(currentEmail, ignoreCase = true) }

    var name by remember { mutableStateOf(student?.name ?: "") }
    var rollNo by remember { mutableStateOf(student?.rollNo ?: "") }
    var email by remember { mutableStateOf(student?.email ?: "") }
    var errorMsg by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text("Edit Profile", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = rollNo,
            onValueChange = { rollNo = it },
            label = { Text("Roll No") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(14.dp))

        if (errorMsg.isNotEmpty()) {
            Text(errorMsg, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.height(8.dp))
        }

        Button(
            onClick = {
                when {
                    name.isBlank() || rollNo.isBlank() || email.isBlank() ->
                        errorMsg = "Please fill all fields"

                    !email.contains("@") ->
                        errorMsg = "Enter valid email"

                    else -> {
                        val ok = AppPrefs.updateStudentProfile(
                            context,
                            oldEmail = currentEmail,
                            updated = StudentModel(
                                name = name.trim(),
                                rollNo = rollNo.trim(),
                                email = email.trim(),
                                password = student?.password ?: ""
                            )
                        )

                        if (!ok) {
                            errorMsg = "Email already exists!"
                        } else {
                            Toast.makeText(context, "Profile Updated ✅", Toast.LENGTH_SHORT).show()
                            onBack()
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Changes")
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
