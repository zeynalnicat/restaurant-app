package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.profile.presentation.ChangeEmailStep
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.TextWithLink
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun VerifyEmailSection(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit
) {
    Column {
        BaseText(
            text = stringResource(Strings.profile_change_email),
            style = BaseTheme.style.s16Medium,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(BaseTheme.dimens.dp12)
        BaseText(
            text = stringResource(Strings.profile_code_info, state.newEmail),
        )

        Spacer(BaseTheme.dimens.dp12)

        BaseTextField(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("verificationCodeField"),
            value = state.code,
            onValueChange = {
                postIntent(ProfileContract.Intent.ChangeCode(it))
            },
            placeholder = stringResource(Strings.profile_enter_verification),
            label = stringResource(Strings.profile_verification_code),
        )

        Spacer(BaseTheme.dimens.dp4)

        if (state.resendAfterSeconds > 0) {
            BaseText(
                text = stringResource(
                    Strings.profile_not_received_with_resend,
                    state.resendAfterSeconds
                ),
                style = BaseTheme.style.s12Regular,
                modifier = Modifier.testTag("resendCountdown")
            )
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp4)
            ) {
                BaseText(
                    text = stringResource(Strings.profile_not_received),
                    style = BaseTheme.style.s12Regular
                )

                TextWithLink(
                    text = stringResource(Strings.profile_resend_code),
                    action = {
                        postIntent(ProfileContract.Intent.RequestEmailChange)
                    }
                )
            }
        }


        Spacer(BaseTheme.dimens.dp12)

        BaseButton(
            text = stringResource(Strings.profile_save_changes),
            onClick = {
                postIntent(ProfileContract.Intent.SubmitEmailChange)
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("saveEmailButton")
        )

        Spacer(BaseTheme.dimens.dp8)

        BaseButton(
            text = stringResource(Strings.profile_back),
            style = ButtonStyle.Secondary,
            onClick = {
                postIntent(ProfileContract.Intent.EnterStep(ChangeEmailStep.EnterEmail))
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("backButton")
        )
    }
}