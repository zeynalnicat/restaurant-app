package com.example.greentasty.feature.auth.reset_password.presentation.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.feature.auth.reset_password.presentation.ResetPasswordContract
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.TextWithLink
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun EnterEmailScreen(
    state: ResetPasswordContract.State,
    postIntent: (ResetPasswordContract.Intent) -> Unit,
    navigateRegister: () -> Unit = {}
) {

    Column(
        modifier = Modifier.fillMaxWidth(),
    ) {
        BaseTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.email,
            error = state.emailError?.ui(),
            onValueChange = { postIntent(ResetPasswordContract.Intent.EmailChanged(it)) },
            label = stringResource(Strings.auth_common_email),
            placeholder = stringResource(Strings.auth_login_email_hint),
            subLabel = stringResource(Strings.auth_login_email_placeholder)

        )

        Spacer(BaseTheme.dimens.dp16)

        BaseButton(
            text = stringResource(Strings.auth_reset_reset_link),
            onClick = { postIntent(ResetPasswordContract.Intent.RequestResetLink) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(BaseTheme.dimens.dp8)

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(Strings.auth_login_no_account_prompt),
                style = BaseTheme.style.s12Regular,
            )

            TextWithLink(
                text = stringResource(Strings.auth_login_create_account_button),
                action = {
                    navigateRegister()
                }
            )


        }
    }

}