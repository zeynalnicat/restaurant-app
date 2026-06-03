package com.example.greentasty.feature.auth.login.presentation

import androidx.compose.ui.text.input.TextFieldValue

sealed interface LoginContract {


    sealed interface Event {
        data class OnEmailChanged(val email: TextFieldValue) : Event
        data class OnPasswordChanged(val password: TextFieldValue) : Event

    }

    data class State(
        val email: TextFieldValue = TextFieldValue(),
        val password: TextFieldValue = TextFieldValue(),
    )

}