package com.example.greentasty.uikit.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun VerificationCodeComponent(
    email: String,
    verificationCode: String,
    resendAfterSeconds: Int,
    onCodeChanged: (String) -> Unit,
    onResendClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier,
    isContinueEnabled: Boolean = verificationCode.isNotBlank(),
    isResendEnabled: Boolean = resendAfterSeconds == 0,
    hintText: String = stringResource(Strings.auth_reset_password_verify_hint, email),
    label: String = stringResource(Strings.auth_reset_password_verification_code),
    placeholder: String = stringResource(Strings.auth_reset_password_enter_code),
    resendTimerText: String = stringResource(
        Strings.auth_reset_not_received_with_seconds,
        resendAfterSeconds
    ),
    resendLinkText: String = stringResource(Strings.auth_reset_resend_code),
    notReceivedText: String = stringResource(Strings.auth_reset_reset_link),
    buttonText: String = stringResource(Strings.common_continue)
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = BaseTheme.dimens.dp16, vertical = BaseTheme.dimens.dp8),
    ) {
        BaseText(
            text = hintText
        )

        Spacer(BaseTheme.dimens.dp8)

        BaseTextField(
            modifier = Modifier.fillMaxWidth(),
            value = verificationCode,
            onValueChange = onCodeChanged,
            label = label,
            placeholder = placeholder,
        )
        Spacer(BaseTheme.dimens.dp4)

        if (!isResendEnabled) {
            BaseText(
                text = resendTimerText,
                style = BaseTheme.style.s12Regular
            )
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
            ) {
                BaseText(
                    text = notReceivedText,
                    style = BaseTheme.style.s12Regular
                )

                TextWithLink(
                    text = resendLinkText,
                    action = onResendClick
                )
            }
        }

        Spacer(BaseTheme.dimens.dp16)

        BaseButton(
            modifier = Modifier.fillMaxWidth(),
            text = buttonText,
            enabled = isContinueEnabled,
            onClick = onContinueClick
        )
    }
}

@DefaultPreview
@Composable
private fun VerificationCodeComponentPreview() {
    VerificationCodeComponent(
        email = "example@mail.com",
        verificationCode = "",
        resendAfterSeconds = 30,
        isResendEnabled = false,
        isContinueEnabled = false,
        onCodeChanged = {},
        onResendClick = {},
        onContinueClick = {}
    )
}

@DefaultPreview
@Composable
private fun VerificationCodeComponentResendEnabledPreview() {
    VerificationCodeComponent(
        email = "example@mail.com",
        verificationCode = "123456",
        resendAfterSeconds = 0,
        isResendEnabled = true,
        isContinueEnabled = true,
        onCodeChanged = {},
        onResendClick = {},
        onContinueClick = {}
    )
}
