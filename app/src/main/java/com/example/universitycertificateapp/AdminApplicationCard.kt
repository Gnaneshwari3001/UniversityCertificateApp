package com.example.universitycertificateapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdminApplicationCard(
    app: ApplicationModel,
    showActions: Boolean,
    onApprove: () -> Unit,
    onReject: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {

            Text("Application ID: ${app.appId}", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))

            Text("Student Email: ${app.studentEmail}")
            Text("Certificate: ${app.certificateType}")
            Text("Purpose: ${app.purpose}")
            Text("Applied Date: ${app.appliedDate}")
            Spacer(modifier = Modifier.height(6.dp))

            Text("Status: ${app.status}", color = MaterialTheme.colorScheme.primary)

            if (showActions) {
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        modifier = Modifier.weight(1f),
                        onClick = onApprove
                    ) {
                        Text("Approve")
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    OutlinedButton(
                        modifier = Modifier.weight(1f),
                        onClick = onReject
                    ) {
                        Text("Reject")
                    }
                }
            }
        }
    }
}
