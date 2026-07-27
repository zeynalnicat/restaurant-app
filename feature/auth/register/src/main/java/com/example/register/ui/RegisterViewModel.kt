package com.example.register.ui

import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.register.domain.GetCaptchaUseCase
import com.example.register.domain.SignUpUseCase
import com.example.validation.util.FieldValidator
import com.example.validation.util.PasswordValidator
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class RegisterViewModel(
    private val useCase: SignUpUseCase,
    private val getCaptchaUseCase: GetCaptchaUseCase
) : BaseViewModel<RegistrationContract.State, RegistrationContract.Event, RegistrationContract.Effect>(
    RegistrationContract.State()
) {

    init {
        loadCaptcha()
    }

    private fun loadCaptcha() {
        viewModelScope.launch {
            setState { copy(isCaptchaLoading = true) }
            val result = getCaptchaUseCase(Unit)
            if (result.isSuccess) {
                val captcha = result.getOrNull() ?: return@launch
                setState {
                    copy(
                        captchaId = captcha.captchaId,
                        captchaImageBase64 = captcha.imageBase64,
                        captchaAnswer = "",
                        isCaptchaLoading = false
                    )
                }
            } else {
                setState { copy(isCaptchaLoading = false) }
                showError(result.exceptionOrNull()?.message ?: "")
            }
        }
    }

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

            is RegistrationContract.Event.CaptchaAnswerChanged -> {
                setState { copy(captchaAnswer = intent.value, captchaError = null) }
            }

            is RegistrationContract.Event.RefreshCaptcha -> loadCaptcha()

            is RegistrationContract.Event.OnLoginLinkClicked -> {
                sendEffect(RegistrationContract.Effect.NavigateToLogin)
            }

            is RegistrationContract.Event.OnCreateAccountClicked -> signUp()
        }
    }

    private suspend fun signUp() {
        if (currentState.isLoading) return

        setState { copy(isLoading = true) }

        val result = useCase(
            SignUpUseCase.Params(
                firstName = currentState.firstName.trim(),
                lastName = currentState.lastName.trim(),
                email = currentState.email.trim(),
                password = currentState.password,
                captchaId = currentState.captchaId,
                captchaAnswer = currentState.captchaAnswer
            )
        )

        setState { copy(isLoading = false) }

        result.fold(
            onSuccess = {
                sendEffect(RegistrationContract.Effect.NavigateToVerification(email = currentState.email.trim()))
            },
            onFailure = { error ->
                handleSignUpError(error)
            }
        )
    }

    private suspend fun handleSignUpError(error: Throwable) {
        if (error is AppException.HttpException) {
            when {
                error.identifier == "INVALID_CAPTCHA" -> {
                    setState {
                        copy(
                            captchaError = error.uiText ?: UiText.StringResource(Strings.auth_register_captcha_error),
                            captchaAnswer = ""
                        )
                    }
                    loadCaptcha()
                }

                error.isAccountAlreadyExists -> {
                    setState {
                        copy(
                            emailError = error.uiText
                        )
                    }
                }

                else -> showError(error.uiText ?: AppErrors.UNKNOWN_ERROR)
            }
        } else {
            val message = if (error is AppException) error.uiText else error.message?.ui()
            showError(message ?: AppErrors.UNKNOWN_ERROR)
        }
    }
}