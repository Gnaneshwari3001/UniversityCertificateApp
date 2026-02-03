package com.example.universitycertificateapp

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object AppUtils {

    fun generateAppId(): String {
        return "APP" + System.currentTimeMillis()
    }

    fun generatePaymentId(): String {
        return "PAY" + System.currentTimeMillis()
    }

    fun getCurrentDateTime(): String {
        val sdf = SimpleDateFormat("dd-MM-yyyy  hh:mm a", Locale.getDefault())
        return sdf.format(Date())
    }
}
