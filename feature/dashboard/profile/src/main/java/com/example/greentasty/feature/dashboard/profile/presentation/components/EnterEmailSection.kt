package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun EnterEmailSection(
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
            text = buildAnnotatedString {
                withStyle(
                    style = BaseTheme.style.s14Medium.toSpanStyle()
                ) {
                    append(stringResource(Strings.profile_current_email))
                }
                append(" ")
                append(state.profile.email)
            }
        )

        Spacer(BaseTheme.dimens.dp16)

        BaseTextField(
            value = state.newEmail,
            onValueChange = {
                postIntent(ProfileContract.Intent.ChangeEmail(it))
            },
            error = state.changeEmailError?.ui(),
            placeholder = stringResource(Strings.profile_enter_email),
            label = stringResource(Strings.profile_new_email),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("newEmailField"),
            subLabel = stringResource(Strings.auth_login_email_placeholder)
        )

        Spacer(BaseTheme.dimens.dp16)

        BaseButton(
            text = stringResource(Strings.profile_send_code),
            onClick = {
                postIntent(ProfileContract.Intent.RequestEmailChange)
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("sendCodeButton")
        )
    }

}