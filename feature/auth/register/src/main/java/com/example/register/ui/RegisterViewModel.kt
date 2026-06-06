package com.example.register.ui

import com.example.greentasty.core.common.BaseViewModel
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class RegisterViewModel :
    BaseViewModel<RegistrationContract.State, RegistrationContract.Event, RegistrationContract.Effect>(
        RegistrationContract.State()
    ) {

    override suspend fun handleIntent(intent: RegistrationContract.Event) {
        when (intent) {
            is RegistrationContract.Event.FirstNameChanged -> {
                setState { copy(firstName = intent.value) }
            }

            is RegistrationContract.Event.LastNameChanged -> {
                setState { copy(lastName = intent.value) }
            }

            is RegistrationContract.Event.EmailChanged -> {
                setState { copy(email = intent.value) }
            }

            is RegistrationContract.Event.PasswordChanged -> {
                setState { copy(password = intent.value) }
            }

            is RegistrationContract.Event.ConfirmPasswordChanged -> {
                setState { copy(confirmPassword = intent.value) }
            }

            RegistrationContract.Event.TogglePasswordVisibility -> {
                setState { copy(isPasswordVisible = !isPasswordVisible) }
            }
        }
    }
}