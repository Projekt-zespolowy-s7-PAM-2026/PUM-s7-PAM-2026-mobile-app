package com.michi.mobile.ui.auth.checkemail

data class CheckEmailUiState(
    val email: String = "",
)

sealed interface CheckEmailEvent {
    data object BackToLoginClicked : CheckEmailEvent
}

sealed interface CheckEmailEffect {
    data object NavigateBackToLogin : CheckEmailEffect
}
