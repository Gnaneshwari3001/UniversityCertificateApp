package com.example.universitycertificateapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(
    onApplyCertificate: () -> Unit,
    onStatus: () -> Unit,
    onPayments: () -> Unit,
    onScholarship: () -> Unit,
    onEditProfile: () -> Unit,
    onGoHome: () -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    val studentName = AppPrefs.getCurrentUserName(context)

    Column(modifier = Modifier.fillMaxSize()) {

        AppTopBar(
            title = "University Portal",
            onLogoClick = onGoHome,
            onEditProfile = onEditProfile,
            onLogout = onLogout
        )

        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Welcome, $studentName ✅", style = MaterialTheme.typography.headlineSmall)

            Spacer(modifier = Modifier.height(25.dp))

            Button(onClick = onApplyCertificate, modifier = Modifier.fillMaxWidth()) {
                Text("Apply Certificate")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(onClick = onStatus, modifier = Modifier.fillMaxWidth()) {
                Text("My Applications Status")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(onClick = onPayments, modifier = Modifier.fillMaxWidth()) {
                Text("Payments")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(onClick = onScholarship, modifier = Modifier.fillMaxWidth()) {
                Text("Scholarship Status")
            }
        }
    }
}
