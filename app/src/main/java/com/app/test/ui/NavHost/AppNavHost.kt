package com.app.test.ui.NavHost

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.app.test.ui.page.LoginScreen
import com.app.test.ui.page.HomeScreen


@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "login" // página inicial
    ) {
        composable("login") { LoginScreen(onLoginSuccess = { 
            navController.navigate("home") {
                popUpTo("login") { inclusive = true } // evita volver al login
            }
        }) }
        composable("home") { HomeScreen() }
    }
}