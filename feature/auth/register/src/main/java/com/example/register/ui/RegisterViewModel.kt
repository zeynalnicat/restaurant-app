package com.example.register.ui

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.register.domain.SignUpUseCase
import com.example.validation.util.FieldValidator
import com.example.validation.util.PasswordValidator
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class RegisterViewModel(private val useCase: SignUpUseCase) :
    BaseViewModel<RegistrationContract.State, RegistrationContract.Event, RegistrationContract.Effect>(
        RegistrationContract.State()
    ) {

    override suspend fun handleIntent(intent: RegistrationContract.Event) {
        when (intent) {
            is RegistrationContract.Event.FirstNameChanged -> {
                setState {
                    copy(
                        firstName = intent.value,
                        firstNameError = FieldValidator.validateFirstName(intent.value)
                    )
                }
            }

            is RegistrationContract.Event.LastNameChanged -> {
                setState {
                    copy(
                        lastName = intent.value,
                        lastNameError = FieldValidator.validateLastName(intent.value)
                    )
                }
            }

            is RegistrationContract.Event.EmailChanged -> {
                val trimmed = intent.value.trim()
                setState {
                    copy(
                        email = intent.value,
                        emailError = FieldValidator.validateEmail(trimmed)
                            ?.let { UiText.StringResource(it) }
                    )
                }
            }

            is RegistrationContract.Event.PasswordChanged -> {
                val rules = PasswordValidator.validate(intent.value)
                setState {
                    copy(
                        password = intent.value,
                        passwordRules = rules,
                        confirmPasswordStatus = PasswordValidator.validateConfirmPassword(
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
                        confirmPasswordStatus = PasswordValidator.validateConfirmPassword(
                            password = password,
                            confirmPassword = intent.value
                        )
                    )
                }
            }

            is RegistrationContract.Event.OnLoginLinkClicked -> {
                    sendEffect(RegistrationContract.Effect.NavigateToLogin)
            }

            is RegistrationContract.Event.OnCreateAccountClicked -> signUp()
        }
    }

    private suspend fun signUp() {
        if (currentState.isLoading) return //prevent double-click

        setState { copy(isLoading = true) }

        val result = useCase(
            SignUpUseCase.Params(
                firstName = currentState.firstName.trim(),
                lastName = currentState.lastName.trim(),
                email = currentState.email.trim(),
                password = currentState.password
            )
        )

        setState { copy(isLoading = false) }

        result.fold(
            onSuccess = {
                sendEffect(RegistrationContract.Effect.NavigateToVerification(email = currentState.email.trim()))
            },
            onFailure = { error ->
                if (error is AppException) {
                    error.uiText?.let { showError(it) }
                    if (error is AppException.HttpException && error.isAccountAlreadyExists) {
                        setState { copy(emailError = error.uiText) }
                    }
                } else {
                    showError(error.message ?: "Unknown error")
                }
            }
        )
    }
}