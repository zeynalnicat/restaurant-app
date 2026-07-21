package com.example.greentasty.feature.auth.reset_password.presentation

import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.feature.auth.reset_password.domain.usecase.ConfirmResetPasswordUseCase
import com.example.greentasty.feature.auth.reset_password.domain.usecase.RequestResetUseCase
import com.example.greentasty.feature.auth.reset_password.domain.usecase.VerifyCodeUseCase
import com.example.validation.util.FieldValidator
import com.example.validation.util.PasswordValidator
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import kotlin.time.Duration.Companion.milliseconds


@KoinViewModel
class ResetPasswordViewModel(
    private val requestResetUseCase: RequestResetUseCase,
    private val verifyCodeUseCase: VerifyCodeUseCase,
    private val confirmResetPasswordUseCase: ConfirmResetPasswordUseCase

) : BaseViewModel<ResetPasswordContract.State, ResetPasswordContract.Intent, ResetPasswordContract.Effect>(
    ResetPasswordContract.State()
) {

    private var timerJob: Job? = null

    override suspend fun handleIntent(intent: ResetPasswordContract.Intent) {
        when (intent) {
            is ResetPasswordContract.Intent.EmailChanged -> {
                setState {
                    copy(
                        email = intent.email,
                        emailError = FieldValidator.validateEmail(intent.email)
                    )
                }
            }

            is ResetPasswordContract.Intent.VerificationCodeChanged -> {
                if (intent.verificationCode.length <= 6) {
                    setState {
                        copy(verificationCode = intent.verificationCode)
                    }
                }

            }

            is ResetPasswordContract.Intent.NewPasswordChanged -> {
                val rules = PasswordValidator.validate(intent.newPassword)
                setState {
                    copy(
                        newPassword = intent.newPassword,
                        passwordRules = rules,
                        confirmPasswordStatus = PasswordValidator.validateConfirmPassword(
                            password = intent.newPassword,
                            confirmPassword = confirmPassword
                        )
                    )
                }
            }

            is ResetPasswordContract.Intent.ConfirmPasswordChanged -> {
                setState {
                    copy(
                        confirmPassword = intent.confirmPassword,
                        confirmPasswordStatus = PasswordValidator.validateConfirmPassword(
                            password = newPassword,
                            confirmPassword = intent.confirmPassword
                        )
                    )
                }
            }

            ResetPasswordContract.Intent.RequestResetLink -> {
                requestResetLink()
            }

            is ResetPasswordContract.Intent.VerifyCode -> {
                verifyCode()
            }

            is ResetPasswordContract.Intent.Submit -> {
                resetPassword()
            }

            is ResetPasswordContract.Intent.StepChanged -> {
                setState {
                    copy(step = intent.step)
                }
            }
        }
    }

    private suspend fun requestResetLink() {
        if (currentState.emailError != null || currentState.email.isBlank()) {
            return
        }
        showLoading()
        requestResetUseCase(RequestResetUseCase.Params(currentState.email)).onSuccess {
            hideLoading()
            setState {
                copy(
                    step = ResetPasswordStep.VerifyCode,
                    resendAfterSeconds = it.resendAfterSeconds
                )
            }
            startResendTimer(it.resendAfterSeconds)
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }

        hideLoading()
    }

    private suspend fun verifyCode() {
        showLoading()
        verifyCodeUseCase(
            VerifyCodeUseCase.Params(
                currentState.email,
                currentState.verificationCode
            )
        ).onSuccess {
            setState {
                copy(
                    step = ResetPasswordStep.Confirm,
                    resetToken = it.resetToken
                )
            }
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()

    }

    private suspend fun resetPassword() {
        showLoading()
        confirmResetPasswordUseCase(
            ConfirmResetPasswordUseCase.Params(
                currentState.resetToken,
                currentState.newPassword
            )
        ).onSuccess {
            showSuccess(UiText.StringResource(Strings.auth_reset_password_success))
            sendEffect(ResetPasswordContract.Effect.NavigateToLogin)
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    fun startResendTimer(secondsFromBackend: Int) {
        timerJob?.cancel()

        setState {
            copy(resendAfterSeconds = secondsFromBackend)
        }

        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000.milliseconds)

                var shouldStop = false

                setState {
                    if (resendAfterSeconds <= 0) {
                        shouldStop = true
                        this
                    } else {
                        copy(resendAfterSeconds = resendAfterSeconds - 1)
                    }
                }

                if (shouldStop) break
            }
        }
    }
}
