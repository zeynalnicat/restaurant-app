package com.example.register.ui

import AppRoute
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.VerificationCodeComponent
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun VerifyRegistrationScreen(email: String,fromLogin: Boolean=false) {
    val viewModel = koinViewModel<VerifyRegistrationViewModel> { parametersOf(email) }
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = LocalNavigation.current.navController


    if (fromLogin) {
        LaunchedEffect(Unit) {
            viewModel.onIntent(
                VerifyRegistrationContract.Event.OnResendClicked
            )
        }
    }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is VerifyRegistrationContract.Effect.NavigateToLogin -> {
                    navController.navigate(AppRoute.Login) {
                        popUpTo(AppRoute.Register) { inclusive = true }
                    }
                }
            }
        }
    }


    val scrollState = rememberScrollState()

    BaseScaffold(
        scrollState = scrollState,
        contentPadding = PaddingValues(BaseTheme.dimens.dp16),
        topBar = {
            BaseAppBar(
                title = stringResource(Strings.auth_register_verify_email),
                leading = {
                    Image(
                        modifier = Modifier.size(
                            BaseTheme.dimens.dp48,

                            ),
                        painter = painterResource(Drawables.logo),
                        contentDescription = null,
                    )
                }
            )
        }
    ) {
        VerificationCodeComponent(
            email = state.email,
            verificationCode = state.code,
            resendAfterSeconds = state.resendAfterSeconds,
            isContinueEnabled = state.isContinueEnabled,
            isResendEnabled = state.isResendEnabled,
            onCodeChanged = { viewModel.onIntent(VerifyRegistrationContract.Event.CodeChanged(it)) },
            onResendClick = { viewModel.onIntent(VerifyRegistrationContract.Event.OnResendClicked) },
            onContinueClick = { viewModel.onIntent(VerifyRegistrationContract.Event.OnContinueClicked) }
        )
    }

}

@DefaultPreview
@Composable
fun VerifyRegistrationScreenPreview() {
    VerifyRegistrationScreen(email = "example@gmail.com")
}
