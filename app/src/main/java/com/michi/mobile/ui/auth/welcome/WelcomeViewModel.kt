package com.michi.mobile.ui.auth.welcome

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import javax.inject.Inject

@HiltViewModel
class WelcomeViewModel @Inject constructor() : ViewModel() {

    private val _effects = Channel<WelcomeEffect>(Channel.BUFFERED)
    val effects: Flow<WelcomeEffect> = _effects.receiveAsFlow()

    fun onEvent(event: WelcomeEvent) {
        when (event) {
            WelcomeEvent.LoginClicked -> _effects.trySend(WelcomeEffect.NavigateToLogin)
            WelcomeEvent.RegisterClicked -> _effects.trySend(WelcomeEffect.NavigateToRegister)
        }
    }
}
