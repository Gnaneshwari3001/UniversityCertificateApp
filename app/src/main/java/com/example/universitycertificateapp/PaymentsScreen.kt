package com.example.universitycertificateapp

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun PaymentsScreen(
    onBack: () -> Unit,
    onGoHome: () -> Unit,
    onEditProfile: () -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    val email = AppPrefs.getCurrentUserEmail(context)

    var paymentType by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }

    var payments by remember { mutableStateOf(mutableListOf<PaymentModel>()) }

    fun refreshPayments() {
        payments = AppPrefs.getPayments(context)
            .filter { it.studentEmail == email }
            .toMutableList()
    }

    LaunchedEffect(Unit) { refreshPayments() }

    Column(modifier = Modifier.fillMaxSize()) {

        AppTopBar(
            title = "Payments",
            onLogoClick = onGoHome,
            onEditProfile = onEditProfile,
            onLogout = onLogout
        )

        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

            Text("Make a Payment", style = MaterialTheme.typography.titleLarge)

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = paymentType,
                onValueChange = { paymentType = it },
                label = { Text("Payment Type (Exam Fee / Certificate Fee)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("Amount") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    if (paymentType.isBlank() || amount.isBlank()) {
                        Toast.makeText(context, "Enter payment details", Toast.LENGTH_SHORT).show()
                    } else {
                        val pay = PaymentModel(
                            paymentId = AppUtils.generatePaymentId(),
                            studentEmail = email,
                            paymentType = paymentType.trim(),
                            amount = amount.trim(),
                            dateTime = AppUtils.getCurrentDateTime()
                        )

                        AppPrefs.addPayment(context, pay)

                        Toast.makeText(context, "Payment Successful ✅", Toast.LENGTH_SHORT).show()

                        paymentType = ""
                        amount = ""
                        refreshPayments()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Pay Now")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("Payment History", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(10.dp))

            if (payments.isEmpty()) {
                Text("No payment records ✅")
            } else {
                payments.forEach { p ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Payment ID: ${p.paymentId}")
                            Text("Type: ${p.paymentType}")
                            Text("Amount: ₹${p.amount}")
                            Text("Time: ${p.dateTime}")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back")
            }
        }
    }
}
