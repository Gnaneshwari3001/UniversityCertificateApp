package com.example.universitycertificateapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val start = if (AppPrefs.isStudentLoggedIn(context)) "dashboard" else "login"

    NavHost(navController = navController, startDestination = start) {

        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onGoToSignup = { navController.navigate("signup") },
                onForgotPassword = { navController.navigate("forgot") },
                onAdminLogin = { navController.navigate("adminLogin") }
            )
        }

        composable("signup") {
            SignupScreen { email, otp ->
                navController.navigate("otp?email=$email&otp=$otp")
            }
        }

        composable(
            route = "otp?email={email}&otp={otp}",
            arguments = listOf(
                navArgument("email") {
                    type = NavType.StringType
                    defaultValue = ""
                },
                navArgument("otp") {
                    type = NavType.StringType
                    defaultValue = ""
                }
            )
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            val otp = backStackEntry.arguments?.getString("otp") ?: ""

            OtpVerifyScreen(
                email = email,
                otpShown = otp,
                onBack = { navController.popBackStack() },
                onVerifiedSuccess = {
                    navController.navigate("login") {
                        popUpTo("signup") { inclusive = true }
                    }
                }
            )
        }


        composable("forgot") {
            ForgotPasswordScreen(onBack = { navController.popBackStack() })
        }

        composable("dashboard") {
            DashboardScreen(
                onApplyCertificate = { navController.navigate("apply") },
                onStatus = { navController.navigate("status") },
                onPayments = { navController.navigate("payments") },
                onScholarship = { navController.navigate("scholarship") },
                onEditProfile = { navController.navigate("editProfile") },
                onGoHome = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                },
                onLogout = {
                    AppPrefs.logoutStudent(context)
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        composable("editProfile") {
            EditProfileScreen(onBack = { navController.popBackStack() })
        }

        composable("apply") {
            ApplyCertificateScreen(
                onBack = { navController.popBackStack() },
                onSubmit = { navController.popBackStack() },
                onGoHome = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                },
                onEditProfile = { navController.navigate("editProfile") },
                onLogout = {
                    AppPrefs.logoutStudent(context)
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        composable("status") {
            MyApplicationsScreen(
                onBack = { navController.popBackStack() },
                onGoHome = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                },
                onEditProfile = { navController.navigate("editProfile") },
                onLogout = {
                    AppPrefs.logoutStudent(context)
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        composable("payments") {
            PaymentsScreen(
                onBack = { navController.popBackStack() },
                onGoHome = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                },
                onEditProfile = { navController.navigate("editProfile") },
                onLogout = {
                    AppPrefs.logoutStudent(context)
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        composable("scholarship") {
            ScholarshipScreen(
                onBack = { navController.popBackStack() },
                onGoHome = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                },
                onEditProfile = { navController.navigate("editProfile") },
                onLogout = {
                    AppPrefs.logoutStudent(context)
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        // ✅ Admin Login
        composable("adminLogin") {
            AdminLoginScreen(
                onBack = { navController.popBackStack() },
                onAdminLoginSuccess = {
                    navController.navigate("admin") {
                        popUpTo("adminLogin") { inclusive = true }
                    }
                }
            )
        }

        // ✅ Protected Admin Screen
        composable("admin") {
            val isAdmin = AppPrefs.isAdminLoggedIn(context)

            if (!isAdmin) {
                navController.navigate("adminLogin")
            } else {
                AdminScreen(
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
