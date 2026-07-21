package com.example.greentasty.feature.auth.reset_password.presentation.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.auth.reset_password.presentation.ResetPasswordContract
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.validation.components.PasswordTextField
import com.example.validation.components.PasswordValidationContent
import com.example.validation.components.PasswordValidationItem
import com.example.validation.model.PasswordStrength


@Composable
fun ConfirmScreen(
    state: ResetPasswordContract.State,
    postIntent: (ResetPasswordContract.Intent) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        PasswordTextField(
            value = state.newPassword,
            label = stringResource(
                Strings.profile_new_password
            ),
            placeholder = stringResource(Strings.profile_enter_new_password),
            onValueChange = {
                postIntent(ResetPasswordContract.Intent.NewPasswordChanged(it))
            },
            imeAction = ImeAction.Next,
            passwordStrength = state.passwordStrength,
            labelSuffix = state.passwordStrength?.let { strength ->
                {
                    PasswordValidationItem(
                        text = strength.name,
                        dotColor = strength.color
                    )
                }
            }
        )

        if (state.passwordStrength != PasswordStrength.Strong) {
            Spacer(BaseTheme.dimens.dp4)
            PasswordValidationContent(rules = state.passwordRules)
        }

        Spacer(height = BaseTheme.dimens.dp8)

        PasswordTextField(
            placeholder = stringResource(Strings.profile_enter_confirm_password),
            value = state.confirmPassword,
            label = stringResource(
                Strings.auth_common_confirm_password
            ),
            imeAction = ImeAction.Done,
            onValueChange = {
                postIntent(ResetPasswordContract.Intent.ConfirmPasswordChanged(it))
            },
        )

        if (state.passwordStrength != PasswordStrength.Strong) {
            Spacer(BaseTheme.dimens.dp4)
            PasswordValidationItem(
                text = stringResource(Strings.auth_register_confirm_password_error),
                textColor = state.confirmPasswordStatus.color,
                dotColor = state.confirmPasswordStatus.color
            )
        }

        Spacer(BaseTheme.dimens.dp16)

        BaseButton(
            enabled = state.isConfirmPasswordEnabled,
            text = stringResource(Strings.auth_reset_password_title),
            onClick = {
                postIntent(ResetPasswordContract.Intent.Submit)
            },
            modifier = Modifier.fillMaxWidth()
        )
    }

}
