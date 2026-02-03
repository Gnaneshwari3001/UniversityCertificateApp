package com.example.universitycertificateapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ScholarshipScreen(
    onBack: () -> Unit,
    onGoHome: () -> Unit,
    onEditProfile: () -> Unit,
    onLogout: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        AppTopBar(
            title = "Scholarship Status",
            onLogoClick = onGoHome,
            onEditProfile = onEditProfile,
            onLogout = onLogout
        )

        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Scholarship Status", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(15.dp))

            Text("Status: Not Applied ❌")
            Text("If applied: Pending / Approved ✅")

            Spacer(modifier = Modifier.height(25.dp))

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back")
            }
        }
    }
}
