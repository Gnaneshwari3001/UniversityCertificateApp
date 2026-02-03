package com.example.universitycertificateapp

data class PaymentModel(
    val paymentId: String,
    val studentEmail: String,
    val paymentType: String,
    val amount: String,
    val dateTime: String
)
