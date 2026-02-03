package com.example.universitycertificateapp

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun OtpVerifyScreen(

    email: String,
    otpShown: String,
    onBack: () -> Unit,
    onVerifiedSuccess: () -> Unit
) {
    val context = LocalContext.current

    var otpInput by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf("") }

    // ✅ OTP value changes when resend happens
    var currentOtp by remember { mutableStateOf(otpShown) }

    // ✅ Timer state
    var timeLeft by remember { mutableStateOf(30) }
    var resendEnabled by remember { mutableStateOf(false) }

    // ✅ Countdown timer whenever OTP changes
    LaunchedEffect(currentOtp) {
        timeLeft = 30
        resendEnabled = false

        while (timeLeft > 0) {
            delay(1000)
            timeLeft--
        }
        resendEnabled = true
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Verify Account", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(10.dp))

        Text("Email: $email")

        Spacer(modifier = Modifier.height(8.dp))

        // ✅ Demo OTP shown here
        Text("OTP (Demo): $currentOtp")

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = otpInput,
            onValueChange = { otpInput = it },
            label = { Text("Enter OTP") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (errorMsg.isNotEmpty()) {
            Text(errorMsg, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.height(10.dp))
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                when {
                    otpInput.trim().length != 6 -> {
                        errorMsg = "Enter 6 digit OTP"
                    }

                    AppPrefs.verifyOtp(context, email, otpInput.trim()) -> {
                        AppPrefs.markStudentVerified(context, email)
                        Toast.makeText(context, "Verified ✅ Please Login", Toast.LENGTH_SHORT).show()
                        onVerifiedSuccess()
                    }

                    else -> {
                        errorMsg = "Invalid OTP ❌"
                    }
                }
            }
        ) {
            Text("Verify")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // ✅ Resend OTP with timer
        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            enabled = resendEnabled,
            onClick = {
                val newOtp = AppPrefs.generateOtp(context, email)
                currentOtp = newOtp
                otpInput = ""
                errorMsg = ""
                Toast.makeText(context, "New OTP Generated ✅", Toast.LENGTH_SHORT).show()
            }
        ) {
            Text(if (resendEnabled) "Resend OTP" else "Resend OTP in $timeLeft sec")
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
