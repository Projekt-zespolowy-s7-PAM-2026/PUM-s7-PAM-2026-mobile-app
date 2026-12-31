package com.michi.mobile.ui.auth.forgotpassword

import androidx.annotation.StringRes

data class ForgotPasswordUiState(
    val email: String = "",
    val isLoading: Boolean = false,
    @param:StringRes val errorMessageRes: Int? = null,
)

sealed interface ForgotPasswordEvent {
    data class EmailChanged(val value: String) : ForgotPasswordEvent
    data object SubmitClicked : ForgotPasswordEvent
    data object BackToLoginClicked : ForgotPasswordEvent
}

sealed interface ForgotPasswordEffect {
    data class NavigateToCheckEmail(val email: String) : ForgotPasswordEffect
    data object NavigateBackToLogin : ForgotPasswordEffect
}
