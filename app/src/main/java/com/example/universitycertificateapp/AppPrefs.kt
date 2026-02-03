package com.example.universitycertificateapp

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object AppPrefs {

    private const val PREF_NAME = "university_portal_prefs"

    // ✅ Student session
    private const val KEY_IS_LOGGED_IN = "is_logged_in"
    private const val KEY_CURRENT_USER_EMAIL = "current_user_email"

    // ✅ Students list
    private const val KEY_STUDENTS = "students_list"

    // ✅ Applications list
    private const val KEY_APPLICATIONS = "applications_list"

    // ✅ Payments list
    private const val KEY_PAYMENTS = "payments_list"

    // ✅ Admin login
    private const val KEY_ADMIN_LOGGED_IN = "admin_logged_in"

    // ✅ OTP
    private const val KEY_OTP_EMAIL = "otp_email"
    private const val KEY_OTP_CODE = "otp_code"

    private val gson = Gson()

    // ---------------- STUDENTS ----------------
    fun getStudents(context: Context): MutableList<StudentModel> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_STUDENTS, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<StudentModel>>() {}.type
        return gson.fromJson(json, type)
    }

    private fun saveStudents(context: Context, list: MutableList<StudentModel>) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_STUDENTS, gson.toJson(list)).apply()
    }

    fun registerStudent(context: Context, student: StudentModel): Boolean {
        val students = getStudents(context)
        if (students.any { it.email.equals(student.email, ignoreCase = true) }) return false
        students.add(student)
        saveStudents(context, students)
        return true
    }

    fun isStudentVerified(context: Context, email: String): Boolean {
        val students = getStudents(context)
        return students.find { it.email.equals(email, ignoreCase = true) }?.isVerified == true
    }

    fun validateStudentLogin(context: Context, email: String, password: String): Boolean {
        val students = getStudents(context)
        return students.any {
            it.email.equals(email, ignoreCase = true) && it.password == password
        }
    }

    fun loginStudent(context: Context, email: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putString(KEY_CURRENT_USER_EMAIL, email)
            .apply()
    }

    fun logoutStudent(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, false)
            .remove(KEY_CURRENT_USER_EMAIL)
            .apply()
    }

    fun isStudentLoggedIn(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun getCurrentUserEmail(context: Context): String {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_CURRENT_USER_EMAIL, "") ?: ""
    }

    fun getCurrentUserName(context: Context): String {
        val email = getCurrentUserEmail(context)
        return getStudents(context).find { it.email.equals(email, ignoreCase = true) }?.name ?: "Student"
    }

    fun resetPassword(context: Context, email: String, newPassword: String): Boolean {
        val students = getStudents(context)
        val index = students.indexOfFirst { it.email.equals(email, ignoreCase = true) }
        if (index == -1) return false

        students[index] = students[index].copy(password = newPassword)
        saveStudents(context, students)
        return true
    }

    fun updateStudentProfile(context: Context, oldEmail: String, updated: StudentModel): Boolean {
        val students = getStudents(context)

        val emailChanged = !oldEmail.equals(updated.email, ignoreCase = true)
        if (emailChanged && students.any { it.email.equals(updated.email, ignoreCase = true) }) return false

        val index = students.indexOfFirst { it.email.equals(oldEmail, ignoreCase = true) }
        if (index == -1) return false

        students[index] = updated
        saveStudents(context, students)

        val currentEmail = getCurrentUserEmail(context)
        if (currentEmail.equals(oldEmail, ignoreCase = true)) {
            loginStudent(context, updated.email)
        }
        return true
    }

    // ---------------- OTP ----------------
    fun generateOtp(context: Context, email: String): String {
        val otp = (100000..999999).random().toString()
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        prefs.edit()
            .putString(KEY_OTP_EMAIL, email)
            .putString(KEY_OTP_CODE, otp)
            .apply()

        return otp
    }

    fun verifyOtp(context: Context, email: String, otp: String): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val savedEmail = prefs.getString(KEY_OTP_EMAIL, null)
        val savedOtp = prefs.getString(KEY_OTP_CODE, null)
        return savedEmail == email && savedOtp == otp
    }

    fun markStudentVerified(context: Context, email: String) {
        val students = getStudents(context)
        val index = students.indexOfFirst { it.email.equals(email, ignoreCase = true) }
        if (index != -1) {
            students[index] = students[index].copy(isVerified = true)
            saveStudents(context, students)
        }
    }

    // ---------------- APPLICATIONS ----------------
    fun getApplications(context: Context): MutableList<ApplicationModel> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_APPLICATIONS, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<ApplicationModel>>() {}.type
        return gson.fromJson(json, type)
    }

    private fun saveApplications(context: Context, list: MutableList<ApplicationModel>) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_APPLICATIONS, gson.toJson(list)).apply()
    }

    fun addApplication(context: Context, app: ApplicationModel) {
        val list = getApplications(context)
        list.add(app)
        saveApplications(context, list)
    }

    fun deleteApplication(context: Context, appId: String) {
        val list = getApplications(context)
        list.removeAll { it.appId == appId }
        saveApplications(context, list)
    }

    fun updateApplicationStatus(context: Context, appId: String, newStatus: String) {
        val list = getApplications(context)
        val index = list.indexOfFirst { it.appId == appId }
        if (index != -1) {
            list[index].status = newStatus
            saveApplications(context, list)
        }
    }

    // ---------------- PAYMENTS ----------------
    fun getPayments(context: Context): MutableList<PaymentModel> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_PAYMENTS, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<PaymentModel>>() {}.type
        return gson.fromJson(json, type)
    }

    private fun savePayments(context: Context, list: MutableList<PaymentModel>) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_PAYMENTS, gson.toJson(list)).apply()
    }

    fun addPayment(context: Context, payment: PaymentModel) {
        val list = getPayments(context)
        list.add(payment)
        savePayments(context, list)
    }

    // ---------------- ADMIN ----------------
    fun adminLogin(context: Context, adminId: String, password: String): Boolean {
        if (adminId == "admin" && password == "admin123") {
            val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            prefs.edit().putBoolean(KEY_ADMIN_LOGGED_IN, true).apply()
            return true
        }
        return false
    }

    fun adminLogout(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_ADMIN_LOGGED_IN, false).apply()
    }

    fun isAdminLoggedIn(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_ADMIN_LOGGED_IN, false)
    }
}
