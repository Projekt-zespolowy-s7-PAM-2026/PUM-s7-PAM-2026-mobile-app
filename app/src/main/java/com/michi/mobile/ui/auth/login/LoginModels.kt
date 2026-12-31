package com.michi.mobile.ui.auth.login

import androidx.annotation.StringRes

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val passwordVisible: Boolean = false,
    val isLoading: Boolean = false,
    @param:StringRes val errorMessageRes: Int? = null,
)

sealed interface LoginEvent {
    data class EmailChanged(val value: String) : LoginEvent
    data class PasswordChanged(val value: String) : LoginEvent
    data object TogglePasswordVisibility : LoginEvent
    data object SubmitLogin : LoginEvent
    data object GoogleSignInClicked : LoginEvent
    data object ForgotPasswordClicked : LoginEvent
    data object RegisterClicked : LoginEvent
}

sealed interface LoginEffect {
    data object NavigateToHome : LoginEffect
    data class ShowError(@param:StringRes val messageRes: Int) : LoginEffect
}
