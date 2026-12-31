package com.michi.mobile.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.michi.mobile.ui.auth.checkemail.CheckEmailScreen
import com.michi.mobile.ui.auth.forgotpassword.ForgotPasswordScreen
import com.michi.mobile.ui.auth.login.LoginScreen
import com.michi.mobile.ui.auth.onboarding.OnboardingScreen
import com.michi.mobile.ui.auth.welcome.WelcomeScreen
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

private val STARTUP_RELOAD_DELAY = 450.milliseconds

@Composable
fun AppNavigation(
    hasCompletedOnboarding: Boolean?,
    onCompleteOnboarding: () -> Unit,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    var startupGateOpen by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(hasCompletedOnboarding) {
        if (hasCompletedOnboarding != null && !startupGateOpen) {
            delay(STARTUP_RELOAD_DELAY)
            startupGateOpen = true
        }
    }

    if (!startupGateOpen || hasCompletedOnboarding == null) {
        StartupReloadView()
        return
    }

    val startDestination: Screen =
        if (hasCompletedOnboarding) Screen.Welcome else Screen.Onboarding

    Scaffold(modifier = modifier) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { appEnterTransition() },
            exitTransition = { appExitTransition() },
            popEnterTransition = { appPopEnterTransition() },
            popExitTransition = { appPopExitTransition() },
        ) {
            authNavGraph(
                navController = navController,
                onCompleteOnboarding = onCompleteOnboarding,
            )
        }
    }
}

private fun NavGraphBuilder.authNavGraph(
    navController: NavHostController,
    onCompleteOnboarding: () -> Unit,
) {
    composable<Screen.Onboarding> {
        OnboardingScreen(
            onFinished = {
                onCompleteOnboarding()
                navController.navigate(Screen.Welcome) {
                    popUpTo(Screen.Onboarding) { inclusive = true }
                }
            },
        )
    }

    composable<Screen.Welcome> {
        WelcomeScreen(
            onLoginClick = { navController.navigate(Screen.Login) },
            onRegisterClick = {
                // docelowo: navController.navigate(Screen.Register)
            },
        )
    }

    composable<Screen.Login> {
        LoginScreen(
            onLoginSuccess = {
                // docelowo: navController.navigate(Screen.Home)
            },
            onRegisterClick = {
                // docelowo: navController.navigate(Screen.Register)
            },
            onForgotPasswordClick = {
                navController.navigate(Screen.ForgotPassword)
            },
        )
    }

    composable<Screen.ForgotPassword> {
        ForgotPasswordScreen(
            onNavigateToCheckEmail = { email ->
                navController.navigate(Screen.CheckEmail(email))
            },
            onBackToLogin = {
                navController.popBackStack()
            },
        )
    }

    composable<Screen.CheckEmail> { backStackEntry ->
        val route = backStackEntry.toRoute<Screen.CheckEmail>()
        CheckEmailScreen(
            email = route.email,
            onBackToLogin = {
                navController.navigate(Screen.Login) {
                    popUpTo(Screen.Login) { inclusive = true }
                }
            },
        )
    }
}

@Composable
private fun StartupReloadView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        AnimatedVisibility(
            visible = true,
            enter = fadeIn(animationSpec = navigationTween()),
            exit = fadeOut(animationSpec = navigationTween()),
        ) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }
    }
}
