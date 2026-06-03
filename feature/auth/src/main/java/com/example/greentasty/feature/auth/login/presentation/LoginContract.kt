package com.example.greentasty.feature.auth.login.presentation

import androidx.compose.ui.text.input.TextFieldValue

sealed interface LoginContract {


    sealed interface Event {
        data class EmailChanged(val email: TextFieldValue) : Event
        data class PasswordChanged(val password: TextFieldValue) : Event

    }

    data class State(
        val email: TextFieldValue = TextFieldValue(),
        val password: TextFieldValue = TextFieldValue(),
        val errorMessage: String? = null,
    )

}