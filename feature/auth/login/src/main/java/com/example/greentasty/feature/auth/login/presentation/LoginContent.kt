package com.example.greentasty.feature.auth.login.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.auth.login.presentation.components.ContinueWithGoogleButton
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.ErrorMessageContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.TextWithLink
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.validation.components.PasswordTextField


@Composable
fun LoginContent(
    state: LoginContract.State,
    postIntent: (LoginContract.Intent) -> Unit = {},
    navigateRegister: () -> Unit = {},
    navigateResetPassword: ()->Unit = {},
) {


    val scrollState = rememberScrollState()


    BaseScaffold(
        scrollState = scrollState,
        contentPadding = PaddingValues(BaseTheme.dimens.dp16),
        topBar = {
            BaseAppBar(
                title = stringResource(Strings.auth_login_title),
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

        state.errorMessage?.let {
            ErrorMessageContainer(
                message = it,
                modifier = Modifier.fillMaxWidth().testTag("errorMessageContainer")
            )
        }

        Spacer(BaseTheme.dimens.dp16)


        ContinueWithGoogleButton {
            postIntent(LoginContract.Intent.LoginWithGoogle)
        }


        Spacer(BaseTheme.dimens.dp16)

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
        ) {
            HorizontalDivider(
                modifier = Modifier.weight(1f)
            )

            BaseText(
                text = stringResource(Strings.auth_with_email),
                style = BaseTheme.style.s12Regular
            )

            HorizontalDivider(
                modifier = Modifier.weight(1f)
            )

        }


        Spacer(BaseTheme.dimens.dp16)

        BaseTextField(
            modifier = Modifier.fillMaxWidth().testTag("emailField"),
            value = state.email,
            error = state.emailFieldError,
            errorTestTag = "emailFieldError",
            showErrorBorder = state.emailFieldError != null,
            onValueChange = { postIntent(LoginContract.Intent.EmailChanged(it)) },
            label = stringResource(Strings.auth_common_email),
            subLabel = stringResource(Strings.auth_login_email_placeholder),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
            placeholder = stringResource(Strings.auth_login_email_hint)

        )

        Spacer(BaseTheme.dimens.dp8)

        PasswordTextField(
            modifier = Modifier.testTag("passwordField"),
            showErrorBorder = state.passwordFieldError != null,
            error = state.passwordFieldError?.asString(),
            errorTestTag = "passwordFieldError",
            value = state.password,
            onValueChange = { postIntent(LoginContract.Intent.PasswordChanged(it)) },
            imeAction = ImeAction.Done
        )

        Spacer(BaseTheme.dimens.dp4)

        TextWithLink(
            text = stringResource(Strings.auth_common_forgot_password),
            action = {
                navigateResetPassword()
            }
        )

        Spacer(BaseTheme.dimens.dp24)

        BaseButton(
            modifier = Modifier.fillMaxWidth().testTag("loginButton"),
            isLoading = state.isLoading,
            enabled = state.emailFieldError != AppErrors.INVALID_EMAIL && (state.email.isNotEmpty() && state.password.isNotEmpty()),
            text = stringResource(Strings.auth_login_title),
            onClick = {
                postIntent(LoginContract.Intent.Login)
            }
        )


        Spacer(BaseTheme.dimens.dp8)

        BaseButton(
            text = stringResource(Strings.auth_login_as_guest),
            onClick = {
                postIntent(LoginContract.Intent.LoginAsGuest)
            }
            ,
            modifier = Modifier.fillMaxWidth(),
            style = ButtonStyle.Secondary,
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

@DefaultPreview
@Composable
private fun LoginContentPreview() {
    LoginContent(
        state = LoginContract.State(
            errorMessage = AppErrors.accountLocked
        )
    )
}