package com.example.register.ui

import android.graphics.BitmapFactory
import android.util.Base64
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.TextWithLink
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.validation.components.PasswordTextField
import com.example.validation.components.PasswordValidationContent
import com.example.validation.components.PasswordValidationItem
import com.example.validation.model.PasswordStrength
import com.example.validation.model.ValidationStatus

@Composable
fun RegistrationContent(
    state: RegistrationContract.State,
    handleIntent: (RegistrationContract.Event) -> Unit
) {
    val scrollState = rememberScrollState()

    BaseScaffold(
        contentPadding = PaddingValues(BaseTheme.dimens.dp16),
        topBar = {
            BaseAppBar(
                title = stringResource(Strings.auth_register_title),
                leading = {
                    Image(
                        modifier = Modifier.size(BaseTheme.dimens.dp48),
                        imageVector = ImageVector.vectorResource(Drawables.logo),
                        contentDescription = "Logo",
                    )
                }
            )
        },
        applyImePadding = true,
        scrollState = scrollState
    ) {
        BaseTextField(
            value = state.firstName,
            onValueChange = { handleIntent(RegistrationContract.Event.FirstNameChanged(it)) },
            label = stringResource(Strings.auth_register_first_name_label),
            error = state.firstNameError?.ui(),
            errorTestTag = "firstNameFieldError",
            placeholder = stringResource(Strings.auth_register_first_name_hint),
            subLabel = stringResource(Strings.auth_register_first_name_placeholder),
            modifier = Modifier.fillMaxWidth().testTag("firstNameField"),
        )

        Spacer(BaseTheme.dimens.dp8)

        BaseTextField(
            value = state.lastName,
            onValueChange = { handleIntent(RegistrationContract.Event.LastNameChanged(it)) },
            label = stringResource(Strings.auth_register_last_name_label),
            error = state.lastNameError?.ui(),
            errorTestTag = "lastNameFieldError",
            placeholder = stringResource(Strings.auth_register_last_name_hint),
            subLabel = stringResource(Strings.auth_register_last_name_placeholder),
            modifier = Modifier.fillMaxWidth().testTag("lastNameField"),
        )

        Spacer(Modifier.height(8.dp))

        BaseTextField(
            value = state.email,
            onValueChange = { handleIntent(RegistrationContract.Event.EmailChanged(it)) },
            label = stringResource(Strings.auth_common_email),
            error = state.emailError,
            errorTestTag = "emailFieldError",
            placeholder = stringResource(Strings.auth_login_email_hint),
            subLabel = stringResource(Strings.auth_login_email_placeholder),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth().testTag("emailField"),
        )

        Spacer(BaseTheme.dimens.dp8)

        PasswordTextField(
            modifier = Modifier.testTag("passwordField"),
            value = state.password,
            onValueChange = { handleIntent(RegistrationContract.Event.PasswordChanged(it)) },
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

        Spacer(BaseTheme.dimens.dp8)

        PasswordTextField(
            modifier = Modifier.testTag("confirmPasswordField"),
            value = state.confirmPassword,
            onValueChange = { handleIntent(RegistrationContract.Event.ConfirmPasswordChanged(it)) },
            label = stringResource(Strings.auth_register_confirm_password_label),
            placeholder = stringResource(Strings.auth_register_confirm_password_label),
            enabled = state.isConfirmPasswordEnabled,
            imeAction = ImeAction.Done,
            showErrorBorder = state.confirmPasswordStatus == ValidationStatus.FAILED
        )

        if (state.passwordStrength != PasswordStrength.Strong) {
            Spacer(BaseTheme.dimens.dp4)
            PasswordValidationItem(
                text = stringResource(Strings.auth_register_confirm_password_error),
                textColor = state.confirmPasswordStatus.color,
                dotColor = state.confirmPasswordStatus.color
            )
        }

        Spacer(BaseTheme.dimens.dp8)

        val captchaBitmap = remember(state.captchaImageBase64) {
            if (state.captchaImageBase64.isNotEmpty()) {
                try {
                    val bytes = Base64.decode(state.captchaImageBase64, Base64.DEFAULT)
                    BitmapFactory.decodeByteArray(bytes, 0, bytes.size)?.asImageBitmap()
                } catch (e: Exception) {
                    null
                }
            } else null
        }

        Box(
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .height(BaseTheme.dimens.dp100)
                .clip(RoundedCornerShape(BaseTheme.dimens.dp8)),
            contentAlignment = Alignment.Center
        ) {
            if (state.isCaptchaLoading) {
                CircularProgressIndicator(modifier = Modifier.size(BaseTheme.dimens.dp32).testTag("captchaLoadingIndicator"))
            } else {
                captchaBitmap?.let { bitmap ->
                    Image(
                        bitmap = bitmap,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(BaseTheme.dimens.dp8),
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }

        Spacer(BaseTheme.dimens.dp8)

        TextWithLink(
            text = stringResource(Strings.auth_register_captcha_refresh),
            action = { handleIntent(RegistrationContract.Event.RefreshCaptcha) }
        )

        Spacer(BaseTheme.dimens.dp8)

        BaseTextField(
            value = state.captchaAnswer,
            onValueChange = { handleIntent(RegistrationContract.Event.CaptchaAnswerChanged(it)) },
            label = stringResource(Strings.auth_register_captcha_label),
            error = state.captchaError,
            errorTestTag = "captchaFieldError",
            placeholder = stringResource(Strings.auth_register_captcha_placeholder),
            modifier = Modifier.fillMaxWidth().testTag("captchaAnswerField"),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done)
        )

        Spacer(BaseTheme.dimens.dp16)

        BaseButton(
            modifier = Modifier.fillMaxWidth().testTag("registerButton"),
            text = stringResource(Strings.auth_register_title),
            enabled = state.isFormValid,
            onClick = { handleIntent(RegistrationContract.Event.OnCreateAccountClicked) },
            isLoading = state.isLoading
        )

        Spacer(BaseTheme.dimens.dp16)

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(Strings.auth_register_already_have_account_prompt),
                style = BaseTheme.style.s12Regular,
            )

            TextWithLink(
                text = stringResource(Strings.auth_register_login_button),
                action = {
                    handleIntent(RegistrationContract.Event.OnLoginLinkClicked)
                }
            )

            Text(
                text = stringResource(Strings.auth_register_instead),
                style = BaseTheme.style.s12Regular,
            )
        }
    }
}

@DefaultPreview
@Composable
private fun RegistrationContentPreview() {
    Column(
        modifier = Modifier.padding(BaseTheme.dimens.dp16),
        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
    ) {
        RegistrationContent(
            RegistrationContract.State(
                firstName = "John",
            ), handleIntent = {})
    }
}