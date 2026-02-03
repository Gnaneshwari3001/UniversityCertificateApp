package com.example.universitycertificateapp

data class ApplicationModel(
    val appId: String,
    val studentEmail: String,
    val certificateType: String,
    val purpose: String,
    val appliedDate: String,
    var status: String = "Pending"
)
