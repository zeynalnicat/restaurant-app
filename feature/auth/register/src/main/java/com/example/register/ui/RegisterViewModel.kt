package com.example.register.ui

import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.auth.shared.components.AuthValidator
import com.example.greentasty.feature.auth.shared.components.PasswordStrength
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class RegisterViewModel :
    BaseViewModel<RegistrationContract.State, RegistrationContract.Event, RegistrationContract.Effect>(
        RegistrationContract.State()
    ) {

    override suspend fun handleIntent(intent: RegistrationContract.Event) {
        when (intent) {
            is RegistrationContract.Event.FirstNameChanged -> {
                setState {
                    copy(
                        firstName = intent.value,
                        firstNameError = AuthValidator.validateName(intent.value)
                    )
                }
            }

            is RegistrationContract.Event.LastNameChanged -> {
                setState {
                    copy(
                        lastName = intent.value,
                        lastNameError = AuthValidator.validateName(intent.value)
                    )
                }
            }

            is RegistrationContract.Event.EmailChanged -> {
                setState {
                    copy(
                        email = intent.value,
                        emailError = AuthValidator.validateEmail(intent.value)
                    )
                }
            }

            is RegistrationContract.Event.PasswordChanged -> {
                val newList = when {
                    intent.value.isEmpty() ->
                        AuthValidator.PasswordValidationRule.initialValidationList.map {
                            it.copy(validationType = AuthValidator.ValidationType.IDLE)
                        }
                    else -> AuthValidator.validatePassword(intent.value)
                }
                setState {
                    copy(
                        password = intent.value,
                        passwordError = null,
                        passwordValidationList = newList,
                        confirmPasswordValidation = AuthValidator.validateConfirmPassword(
                            password = intent.value,
                            confirmPassword = confirmPassword
                        )
                    )
                }
            }

            is RegistrationContract.Event.ConfirmPasswordChanged -> {
                setState {
                    copy(
                        confirmPassword = intent.value,
                        confirmPasswordValidation = AuthValidator.validateConfirmPassword(
                            password = password,
                            confirmPassword = intent.value
                        )
                    )
                }
            }

            is RegistrationContract.Event.OnLoginClicked -> {
                    sendEffect(RegistrationContract.Effect.NavigateToLogin)
            }
        }
    }
}