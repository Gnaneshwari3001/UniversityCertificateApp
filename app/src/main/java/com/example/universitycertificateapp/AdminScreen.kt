package com.example.universitycertificateapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current

    var selectedTab by remember { mutableStateOf(0) } // 0 Pending, 1 Approved, 2 Rejected
    var apps by remember { mutableStateOf(AppPrefs.getApplications(context)) }

    fun refreshApps() {
        apps = AppPrefs.getApplications(context)
    }

    val pendingApps = apps.filter { it.status.equals("Pending", true) }
    val approvedApps = apps.filter { it.status.equals("Approved", true) }
    val rejectedApps = apps.filter { it.status.equals("Rejected", true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin Panel") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            // ✅ Tabs
            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("New (${pendingApps.size})") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Approved (${approvedApps.size})") }
                )
                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    text = { Text("Rejected (${rejectedApps.size})") }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            val listToShow = when (selectedTab) {
                0 -> pendingApps
                1 -> approvedApps
                else -> rejectedApps
            }

            if (listToShow.isEmpty()) {
                Text("No applications found")
            } else {
                LazyColumn {
                    items(listToShow) { app ->
                        AdminApplicationCard(
                            app = app,
                            showActions = selectedTab == 0, // ✅ only allow approve/reject for pending
                            onApprove = {
                                AppPrefs.updateApplicationStatus(context, app.appId, "Approved")
                                refreshApps()
                            },
                            onReject = {
                                AppPrefs.updateApplicationStatus(context, app.appId, "Rejected")
                                refreshApps()
                            }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                    }
                }
            }
        }
    }
}
