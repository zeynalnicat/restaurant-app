package com.example.greentasty.feature.auth.reset_password.presentation.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.auth.reset_password.presentation.ResetPasswordContract
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.TextWithLink
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun VerifyCodeScreen(
    state: ResetPasswordContract.State,
    postIntent: (ResetPasswordContract.Intent) -> Unit
){

    Column(
        modifier = Modifier.fillMaxWidth(),
    ){
        BaseText(
            text = stringResource(Strings.auth_reset_password_verify_hint,state.email)
        )

        Spacer(BaseTheme.dimens.dp8)

        BaseTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.verificationCode,
            onValueChange = { postIntent(ResetPasswordContract.Intent.VerificationCodeChanged(it)) },
            label = stringResource(Strings.auth_reset_password_verification_code),
            placeholder = stringResource(Strings.auth_reset_password_enter_code),

        )
        Spacer(BaseTheme.dimens.dp4)

        if(state.resendAfterSeconds>0){
            BaseText(
                text = stringResource(Strings.auth_reset_not_received_with_seconds,state.resendAfterSeconds),
                style = BaseTheme.style.s12Regular
            )
        }else{

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
            ) {

                BaseText(
                    text = stringResource(Strings.auth_reset_reset_link),
                    style = BaseTheme.style.s12Regular
                )

                TextWithLink(
                    text = stringResource(Strings.auth_reset_resend_code),
                    action = { postIntent(ResetPasswordContract.Intent.RequestResetLink) }
                )
            }


        }


        Spacer(BaseTheme.dimens.dp16)

        BaseButton(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(Strings.common_continue),
            onClick = { postIntent(ResetPasswordContract.Intent.VerifyCode) }
        )
    }

}