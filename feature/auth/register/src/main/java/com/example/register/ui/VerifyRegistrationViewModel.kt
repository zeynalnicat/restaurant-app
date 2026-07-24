package com.example.register.ui

import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.R
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.ui
import com.example.register.domain.ConfirmSignUpUseCase
import com.example.register.domain.ResendVerificationCodeUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import org.koin.core.annotation.InjectedParam
import kotlin.time.Duration.Companion.milliseconds

@KoinViewModel
class VerifyRegistrationViewModel(
    @InjectedParam private val email: String,
    private val confirmUseCase: ConfirmSignUpUseCase,
    private val resendUseCase: ResendVerificationCodeUseCase
) : BaseViewModel<VerifyRegistrationContract.State, VerifyRegistrationContract.Event, VerifyRegistrationContract.Effect>(
    VerifyRegistrationContract.State(email = email)
) {

    private var timerJob: Job? = null

    init {
        startTimer(INITIAL_RESEND_SECONDS)
    }

    override suspend fun handleIntent(intent: VerifyRegistrationContract.Event) {
        when (intent) {
            is VerifyRegistrationContract.Event.CodeChanged ->
            {
                if (intent.value.length <= 6) {
                    setState {
                        copy(code = intent.value)
                    }
                }
            }
            is VerifyRegistrationContract.Event.OnResendClicked -> resendVerificationCode()
            is VerifyRegistrationContract.Event.OnContinueClicked -> confirmSignUp()
        }
    }

    private suspend fun confirmSignUp() {
        showLoading()

        val result = confirmUseCase(
            ConfirmSignUpUseCase.Params(
                email = currentState.email,
                confirmationCode = currentState.code
            )
        )

        hideLoading()

        result.fold(
            onSuccess = {
                showSuccess(UiText.StringResource(R.string.auth_register_confirm_sign_up_success))
                sendEffect(VerifyRegistrationContract.Effect.NavigateToLogin)
            },
            onFailure = { showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR) }
        )
    }

    private suspend fun resendVerificationCode() {
        showLoading()

        val result = resendUseCase(ResendVerificationCodeUseCase.Params(email = currentState.email))

        hideLoading()

        result.fold(
            onSuccess = { response ->
                showSuccess(UiText.StringResource(R.string.auth_register_resend_success))
                startTimer(response.resendAfterSeconds)
            },
            onFailure = { showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR) }
        )
        hideLoading()
    }

    private fun startTimer(seconds: Int) {
        timerJob?.cancel()
        setState { copy(resendAfterSeconds = seconds) }
        timerJob = viewModelScope.launch {
            var remaining = seconds
            while (remaining > 0) {
                delay(1_000.milliseconds)
                remaining--
                setState { copy(resendAfterSeconds = remaining) }
            }
        }
    }

    companion object {
        private const val INITIAL_RESEND_SECONDS = 60
    }
}
