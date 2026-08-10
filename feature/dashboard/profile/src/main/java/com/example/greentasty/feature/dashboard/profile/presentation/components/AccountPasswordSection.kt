package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.ErrorMessageContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.validation.components.PasswordTextField
import com.example.validation.components.PasswordValidationContent
import com.example.validation.components.PasswordValidationItem
import com.example.validation.model.PasswordStrength


@Composable
fun AccountPasswordSection(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit
) {

    CardContainer(
        modifier = Modifier.fillMaxWidth()
    ) {
        BaseText(
            text = stringResource(Strings.profile_change_password),
            style = BaseTheme.style.s16Medium,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(height = BaseTheme.dimens.dp12)


        state.errorMessage.ifEmpty { null }?.let {
            ErrorMessageContainer(
                message = state.errorMessage,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("passwordErrorMessage")
            )

            Spacer(height = BaseTheme.dimens.dp12)
        }


        PasswordTextField(
            value = state.oldPassword,
            label = stringResource(
                Strings.profile_old_password
            ),
            imeAction = ImeAction.Next,
            placeholder = stringResource(Strings.profile_enter_old_password),
            onValueChange = {
                postIntent(ProfileContract.Intent.OldPasswordChanged(it))
            },
            modifier = Modifier.testTag("oldPasswordField")
        )


        Spacer(height = BaseTheme.dimens.dp8)

        PasswordTextField(
            value = state.newPassword,
            label = stringResource(
                Strings.profile_new_password
            ),
            placeholder = stringResource(Strings.profile_enter_new_password),
            onValueChange = {
                postIntent(ProfileContract.Intent.NewPasswordChanged(it))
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
            },
            modifier = Modifier.testTag("newPasswordField")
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
                postIntent(ProfileContract.Intent.ConfirmPasswordChanged(it))
            },
            modifier = Modifier.testTag("confirmPasswordField")
        )

        if (state.passwordStrength != PasswordStrength.Strong) {
            Spacer(BaseTheme.dimens.dp4)
            PasswordValidationItem(
                text = stringResource(Strings.auth_register_confirm_password_error),
                textColor = state.confirmPasswordStatus.color,
                dotColor = state.confirmPasswordStatus.color
            )
        }




        Spacer(height = BaseTheme.dimens.dp16)

        BaseButton(
            text = stringResource(Strings.profile_save_changes),
            onClick = {
                postIntent(ProfileContract.Intent.SavePassword)
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("savePasswordButton")
        )


    }
}