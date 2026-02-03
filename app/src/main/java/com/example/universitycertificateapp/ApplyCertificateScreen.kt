package com.example.universitycertificateapp

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplyCertificateScreen(
    onBack: () -> Unit,
    onSubmit: () -> Unit,
    onGoHome: () -> Unit,
    onEditProfile: () -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current

    val certificateTypes = listOf(
        "Memo",
        "CMM",
        "Provisional Certificate (PC)",
        "Course Completion",
        "Bonafide",
        "OD Certificate",
        "Transcript",
        "Transfer Certificate (TC)",
        "Study Certificate"
    )

    var selectedType by remember { mutableStateOf("") }
    var purpose by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf("") }

    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {

        AppTopBar(
            title = "Apply Certificate",
            showBack = true,
            onBackClick = onBack,
            onLogoClick = onGoHome,
            onEditProfile = onEditProfile,
            onLogout = onLogout
        )


        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

            Spacer(modifier = Modifier.height(10.dp))

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedType,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select Certificate Type") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    certificateTypes.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type) },
                            onClick = {
                                selectedType = type
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = purpose,
                onValueChange = { purpose = it },
                label = { Text("Purpose / Reason") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            if (errorMsg.isNotEmpty()) {
                Text(errorMsg, color = MaterialTheme.colorScheme.error)
                Spacer(modifier = Modifier.height(10.dp))
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    when {
                        selectedType.isBlank() -> errorMsg = "Please select certificate type"
                        purpose.isBlank() -> errorMsg = "Please enter purpose"
                        else -> {
                            errorMsg = ""

                            val email = AppPrefs.getCurrentUserEmail(context)

                            val newApp = ApplicationModel(
                                appId = AppUtils.generateAppId(),
                                studentEmail = email,
                                certificateType = selectedType,
                                purpose = purpose,
                                appliedDate = AppUtils.getCurrentDateTime(),
                                status = "Pending"
                            )

                            AppPrefs.addApplication(context, newApp)

                            Toast.makeText(context, "Application Submitted ✅", Toast.LENGTH_SHORT).show()
                            onSubmit()
                        }
                    }
                }
            ) {
                Text("Submit Application")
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
}
