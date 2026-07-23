package com.example.register.ui

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState

sealed interface VerifyRegistrationContract {

    sealed interface Event : UiIntent {
        data class CodeChanged(val value: String) : Event
        data object OnResendClicked : Event
        data object OnContinueClicked : Event
    }

    data class State(
        val email: String = "",
        val code: String = ""
    ) : UiState {
        val isContinueEnabled: Boolean get() = code.isNotBlank()
    }

    sealed interface Effect : UiEffect {
        data object NavigateToLogin : Effect
    }
}
