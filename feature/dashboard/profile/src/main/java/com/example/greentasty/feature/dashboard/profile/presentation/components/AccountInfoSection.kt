package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextDecoration
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.ProfileAvatar
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun AccountInfoSection(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit
) {

    CardContainer(
        modifier = Modifier.fillMaxWidth(),
        horizontal = Alignment.CenterHorizontally
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp20)
        ) {
            ProfileAvatar(
                uri = null,
                size = BaseTheme.dimens.dp96
            )

            Text(
                text = stringResource(Strings.profile_upload_photo),
                style = BaseTheme.style.s14Medium.copy(
                    textDecoration = TextDecoration.Underline,
                    lineHeight = BaseTheme.dimens.sp24
                )
            )
        }

        Spacer(BaseTheme.dimens.dp12)


        Row(
            verticalAlignment = Alignment.Top,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Text(
                    modifier = Modifier.align(Alignment.Start),
                    text = state.profile.fulName,
                    style = BaseTheme.style.s14Medium
                )

                Text(
                    modifier = Modifier.align(Alignment.Start),
                    text = state.profile.email,
                    style = BaseTheme.style.s14Regular
                )

            }

            Spacer(BaseTheme.dimens.dp16)


            BaseText(
                text = state.profile.accountRole.title,
                style = BaseTheme.style.s14Medium,
                color = BaseTheme.palette.green200

            )
        }


        Spacer(BaseTheme.dimens.dp12)

        BaseTextField(
            value = state.newFirstName.ifEmpty { state.profile.firstName },
            onValueChange = {
                postIntent(ProfileContract.Intent.FirstNameChanged(it))
            },
            error = state.firstNameFieldError.ifEmpty { null },
            label = stringResource(Strings.auth_register_first_name_label),
            subLabel = stringResource(Strings.profile_first_name_example),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(BaseTheme.dimens.dp8)

        BaseTextField(
            value = state.newLastName.ifEmpty { state.profile.lastName },
            onValueChange = {
                postIntent(ProfileContract.Intent.LastNameChanged(it))
            },
            error = state.lastNameFieldError.ifEmpty { null },
            label = stringResource(Strings.auth_register_last_name_label),
            subLabel = stringResource(Strings.profile_last_name_example),
            modifier = Modifier.fillMaxWidth()

        )

        Spacer(BaseTheme.dimens.dp16)

        BaseButton(
            text = stringResource(Strings.profile_save_changes),
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        )


    }
}