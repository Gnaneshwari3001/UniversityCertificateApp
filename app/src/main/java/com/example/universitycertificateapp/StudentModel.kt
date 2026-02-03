package com.example.universitycertificateapp

data class StudentModel(
    val name: String,
    val rollNo: String,
    val email: String,
    val password: String,
    val isVerified: Boolean = false
)
