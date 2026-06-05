package com.example.greentasty.feature.auth.login.presentation

import androidx.compose.ui.text.input.TextFieldValue

sealed interface LoginContract {


    sealed interface Event {
        data class EmailChanged(val email: String) : Event
        data class PasswordChanged(val password: String) : Event

    }

    data class State(
        val email: String = "",
        val password: String = "",
        val errorMessage: String? = null,
    )

}