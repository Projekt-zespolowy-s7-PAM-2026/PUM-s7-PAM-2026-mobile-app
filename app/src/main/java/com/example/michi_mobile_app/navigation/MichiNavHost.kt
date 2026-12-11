package com.example.michi_mobile_app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.michi_mobile_app.ui.screens.*

@Composable
fun MichiNavHost() {
    val nav = rememberNavController()
    NavHost(nav, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(onLogin = { nav.navigate("login") }, onRegister = { nav.navigate("register") })
        }
        composable("login") {
            LoginScreen(onLogin = { _, _ -> }, onGoToRegister = { nav.navigate("register") })
        }
        composable("register") {
            RegisterScreen(onGoToLogin = { nav.navigate("login") })
        }
    }
}