package com.michi.mobile.ui.auth.checkemail

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CheckEmailViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(CheckEmailUiState())
    val uiState: StateFlow<CheckEmailUiState> = _uiState.asStateFlow()

    private val _effects = Channel<CheckEmailEffect>(Channel.BUFFERED)
    val effects: Flow<CheckEmailEffect> = _effects.receiveAsFlow()

    fun setEmail(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onEvent(event: CheckEmailEvent) {
        when (event) {
            CheckEmailEvent.BackToLoginClicked -> {
                _effects.trySend(CheckEmailEffect.NavigateBackToLogin)
            }
        }
    }
}
