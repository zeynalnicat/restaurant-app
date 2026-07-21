package com.example.greentasty.feature.auth.reset_password.presentation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.auth.reset_password.presentation.pages.ConfirmScreen
import com.example.greentasty.feature.auth.reset_password.presentation.pages.EnterEmailScreen
import com.example.greentasty.feature.auth.reset_password.presentation.pages.VerifyCodeScreen
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun ResetPasswordContent(
    state: ResetPasswordContract.State,
    postIntent: (ResetPasswordContract.Intent) -> Unit
) {

    val navigation = LocalNavigation.current.navController


    val scrollState = rememberScrollState()


    BackHandler(enabled = state.step != ResetPasswordStep.EnterEmail) {
        when (state.step) {
            ResetPasswordStep.VerifyCode -> postIntent(ResetPasswordContract.Intent.StepChanged(ResetPasswordStep.EnterEmail))
            ResetPasswordStep.Confirm -> postIntent(ResetPasswordContract.Intent.StepChanged(ResetPasswordStep.VerifyCode))
            else -> {}
        }
    }


    BaseScaffold(
        scrollState = scrollState,
        contentPadding = PaddingValues(BaseTheme.dimens.dp16),
        topBar = {
            BaseAppBar(
                title = when(state.step){
                    ResetPasswordStep.Confirm -> stringResource(Strings.auth_reset_password_title)
                    ResetPasswordStep.EnterEmail -> stringResource(Strings.auth_reset_password_title)
                    ResetPasswordStep.VerifyCode -> stringResource(Strings.auth_reset_password_verify_code_title)
                },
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
    ){
        when (state.step) {
            ResetPasswordStep.EnterEmail -> EnterEmailScreen(
                state = state,
                postIntent = postIntent,
                navigateRegister = {
                    navigation.navigate(AppRoute.Register)
                }
            )

            ResetPasswordStep.VerifyCode -> VerifyCodeScreen(
                state = state,
                postIntent = postIntent
            )

            ResetPasswordStep.Confirm -> ConfirmScreen(
                state = state,
                postIntent = postIntent
            )

        }
    }




}
