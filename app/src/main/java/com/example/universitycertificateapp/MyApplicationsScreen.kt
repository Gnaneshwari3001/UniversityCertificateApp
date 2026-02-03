package com.example.universitycertificateapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun MyApplicationsScreen(
    onBack: () -> Unit,
    onGoHome: () -> Unit,
    onEditProfile: () -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    val email = AppPrefs.getCurrentUserEmail(context)

    var apps by remember { mutableStateOf(mutableListOf<ApplicationModel>()) }

    fun refreshApps() {
        apps = AppPrefs.getApplications(context)
            .filter { it.studentEmail == email }
            .toMutableList()
    }

    LaunchedEffect(Unit) { refreshApps() }

    Column(modifier = Modifier.fillMaxSize()) {

        AppTopBar(
            title = "My Applications",
            onLogoClick = onGoHome,
            onEditProfile = onEditProfile,
            onLogout = onLogout
        )

        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

            Spacer(modifier = Modifier.height(10.dp))

            if (apps.isEmpty()) {
                Text("No applications submitted yet ✅")
            } else {
                apps.forEach { app ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Application ID: ${app.appId}")
                            Text("Certificate: ${app.certificateType}")
                            Text("Purpose: ${app.purpose}")
                            Text("Applied Date: ${app.appliedDate}")
                            Text("Status: ${app.status}")

                            Spacer(modifier = Modifier.height(10.dp))

                            if (app.status == "Pending") {
                                OutlinedButton(
                                    onClick = {
                                        AppPrefs.deleteApplication(context, app.appId)
                                        refreshApps()
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Cancel Application")
                                }
                            }
                        }
                    }
                }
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
