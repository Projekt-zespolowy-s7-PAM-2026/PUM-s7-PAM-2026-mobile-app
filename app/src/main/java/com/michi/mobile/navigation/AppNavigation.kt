package com.michi.mobile.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay

private const val NAVIGATION_ANIMATION_DURATION_MS = 300
private const val STARTUP_RELOAD_DELAY_MS = 450L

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
            delay(STARTUP_RELOAD_DELAY_MS)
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
            composable<Screen.Onboarding> {
                PlaceholderScreen(
                    title = "Onboarding",
                    buttonLabel = "Przejdź dalej",
                    onAction = {
                        onCompleteOnboarding()
                        navController.navigate(Screen.Welcome) {
                            popUpTo(Screen.Onboarding) { inclusive = true }
                        }
                    },
                )
            }

            composable<Screen.Welcome> {
                PlaceholderScreen(
                    title = "Witaj w Michi",
                    buttonLabel = null,
                    onAction = {},
                )
            }
        }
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

@Composable
private fun PlaceholderScreen(
    title: String,
    buttonLabel: String?,
    onAction: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
        )
        if (buttonLabel != null) {
            Button(
                onClick = onAction,
                modifier = Modifier.padding(top = 16.dp),
            ) {
                Text(text = buttonLabel)
            }
        }
    }
}

private fun <T> navigationTween() =
    tween<T>(
        durationMillis = NAVIGATION_ANIMATION_DURATION_MS,
        easing = FastOutSlowInEasing,
    )

private fun AnimatedContentTransitionScope<NavBackStackEntry>.appEnterTransition(): EnterTransition =
    slideIntoContainer(
        AnimatedContentTransitionScope.SlideDirection.Left,
        animationSpec = navigationTween(),
    )

private fun AnimatedContentTransitionScope<NavBackStackEntry>.appExitTransition(): ExitTransition =
    slideOutOfContainer(
        AnimatedContentTransitionScope.SlideDirection.Left,
        animationSpec = navigationTween(),
    )

private fun AnimatedContentTransitionScope<NavBackStackEntry>.appPopEnterTransition(): EnterTransition =
    slideIntoContainer(
        AnimatedContentTransitionScope.SlideDirection.Right,
        animationSpec = navigationTween(),
    )

private fun AnimatedContentTransitionScope<NavBackStackEntry>.appPopExitTransition(): ExitTransition =
    slideOutOfContainer(
        AnimatedContentTransitionScope.SlideDirection.Right,
        animationSpec = navigationTween(),
    )
