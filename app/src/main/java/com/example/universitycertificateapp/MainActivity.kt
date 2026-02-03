package com.example.universitycertificateapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.universitycertificateapp.ui.theme.UniversityCertificateAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            UniversityCertificateAppTheme {
                AppNavigation()
            }
        }
    }
}
