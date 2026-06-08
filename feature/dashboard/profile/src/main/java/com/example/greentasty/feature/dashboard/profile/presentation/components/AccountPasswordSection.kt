package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.ErrorMessageContainer
import com.example.greentasty.uikit.components.PasswordTextField
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun AccountPasswordSection(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit
) {

    CardContainer(
        horizontal = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(Strings.profile_change_password),
            style = BaseTheme.style.s16Medium,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(height = BaseTheme.dimens.dp12)


        state.errorMessage.ifEmpty { null }?.let {
            ErrorMessageContainer(
                message = state.errorMessage,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(height = BaseTheme.dimens.dp12)
        }


        PasswordTextField(
            value = "",
            label = stringResource(
                Strings.profile_old_password
            ),
            onValueChange = {

            },
        )


        Spacer(height = BaseTheme.dimens.dp8)

        PasswordTextField(
            value = state.newPassword,
            label = stringResource(
                Strings.profile_new_password
            ),
            onValueChange = {
                postIntent(ProfileContract.Intent.NewPasswordChanged(it))
            },
        )

        Spacer(height = BaseTheme.dimens.dp8)

        PasswordTextField(
            value = state.confirmPassword,
            label = stringResource(
                Strings.auth_common_confirm_password
            ),
            onValueChange = {
                postIntent(ProfileContract.Intent.ConfirmPasswordChanged(it))
            },
        )

        Spacer(height = BaseTheme.dimens.dp16)

        BaseButton(
            text = stringResource(Strings.profile_save_changes),
            onClick = {
                postIntent(ProfileContract.Intent.SavePassword)
            },
            modifier = Modifier.fillMaxWidth()
        )


    }
}