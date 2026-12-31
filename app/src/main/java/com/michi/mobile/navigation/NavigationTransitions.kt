package com.michi.mobile.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.navigation.NavBackStackEntry

private const val NAVIGATION_ANIMATION_DURATION_MS = 300

internal fun <T> navigationTween() =
    tween<T>(
        durationMillis = NAVIGATION_ANIMATION_DURATION_MS,
        easing = FastOutSlowInEasing,
    )

internal fun AnimatedContentTransitionScope<NavBackStackEntry>.appEnterTransition(): EnterTransition =
    slideIntoContainer(
        AnimatedContentTransitionScope.SlideDirection.Left,
        animationSpec = navigationTween(),
    ) + fadeIn(animationSpec = navigationTween())

internal fun AnimatedContentTransitionScope<NavBackStackEntry>.appExitTransition(): ExitTransition =
    slideOutOfContainer(
        AnimatedContentTransitionScope.SlideDirection.Left,
        animationSpec = navigationTween(),
    ) + fadeOut(animationSpec = navigationTween())

internal fun AnimatedContentTransitionScope<NavBackStackEntry>.appPopEnterTransition(): EnterTransition =
    slideIntoContainer(
        AnimatedContentTransitionScope.SlideDirection.Right,
        animationSpec = navigationTween(),
    ) + fadeIn(animationSpec = navigationTween())

internal fun AnimatedContentTransitionScope<NavBackStackEntry>.appPopExitTransition(): ExitTransition =
    slideOutOfContainer(
        AnimatedContentTransitionScope.SlideDirection.Right,
        animationSpec = navigationTween(),
    ) + fadeOut(animationSpec = navigationTween())
