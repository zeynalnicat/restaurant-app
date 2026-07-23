package com.example.register.ui

import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.R
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.ui
import com.example.register.domain.ConfirmSignUpUseCase
import org.koin.android.annotation.KoinViewModel
import org.koin.core.annotation.InjectedParam

@KoinViewModel
class VerifyRegistrationViewModel(
    @InjectedParam private val email: String,
    private val useCase: ConfirmSignUpUseCase
) : BaseViewModel<VerifyRegistrationContract.State, VerifyRegistrationContract.Event, VerifyRegistrationContract.Effect>(
    VerifyRegistrationContract.State(email = email)
) {

    override suspend fun handleIntent(intent: VerifyRegistrationContract.Event) {
        when (intent) {
            is VerifyRegistrationContract.Event.CodeChanged -> {
                setState { copy(code = intent.value) }
            }

            is VerifyRegistrationContract.Event.OnResendClicked -> {
                // Need timer + resend endpoint
            }

            is VerifyRegistrationContract.Event.OnContinueClicked -> confirmSignUp()
        }
    }

    private suspend fun confirmSignUp() {
        showLoading()

        val result = useCase(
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
}
