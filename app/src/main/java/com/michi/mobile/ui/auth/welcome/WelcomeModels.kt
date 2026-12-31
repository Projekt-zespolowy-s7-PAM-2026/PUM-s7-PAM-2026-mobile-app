package com.michi.mobile.ui.auth.welcome

sealed interface WelcomeEvent {
    data object LoginClicked : WelcomeEvent
    data object RegisterClicked : WelcomeEvent
}

sealed interface WelcomeEffect {
    data object NavigateToLogin : WelcomeEffect
    data object NavigateToRegister : WelcomeEffect
}
