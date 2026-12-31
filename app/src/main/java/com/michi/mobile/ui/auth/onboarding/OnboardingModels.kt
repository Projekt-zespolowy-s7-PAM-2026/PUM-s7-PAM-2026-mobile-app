package com.michi.mobile.ui.auth.onboarding

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector

data class OnboardingPage(
    val icon: ImageVector,
    @param:StringRes val titleRes: Int,
    @param:StringRes val descriptionRes: Int,
)

sealed interface OnboardingEvent {
    data object SkipClicked : OnboardingEvent
    data object FinishClicked : OnboardingEvent
}

sealed interface OnboardingEffect {
    data object NavigateToWelcome : OnboardingEffect
}
