package com.example.greentasty.feature.dashboard.profile.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextDecoration
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.PasswordTextField
import com.example.greentasty.uikit.components.ProfileAvatar
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ProfileContent(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit
) {

    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxWidth()
            .navigationBarsPadding()
            .verticalScroll(scrollState)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BaseTheme.dimens.dp16)
        ) {
            Text(
                text = stringResource(Strings.profile),
                style = BaseTheme.style.s32Medium
            )

            Spacer(BaseTheme.dimens.dp16)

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
                        text = stringResource(Strings.upload_photo),
                        style = BaseTheme.style.s14Medium.copy(
                            textDecoration = TextDecoration.Underline,
                            lineHeight = BaseTheme.dimens.sp24
                        )
                    )
                }

                Spacer(BaseTheme.dimens.dp12)

                Text(
                    modifier = Modifier.align(Alignment.Start),
                    text = "Nijat",
                    style = BaseTheme.style.s14Medium
                )

                Text(
                    modifier = Modifier.align(Alignment.Start),
                    text = "nijat@gmail.com",
                    style = BaseTheme.style.s14Regular
                )

                Spacer(BaseTheme.dimens.dp12)

                BaseTextField(
                    value = TextFieldValue(state.firstName),
                    onValueChange = {

                    },
                    label = stringResource(Strings.first_name),
                    subLabel = stringResource(Strings.first_name_subname),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(BaseTheme.dimens.dp8)

                BaseTextField(
                    value = TextFieldValue(state.lastName),
                    onValueChange = {

                    },
                    label = stringResource(Strings.last_name),
                    subLabel = stringResource(Strings.last_name_subname),
                    modifier = Modifier.fillMaxWidth()

                )

                Spacer(BaseTheme.dimens.dp16)

                BaseButton(
                    text = stringResource(Strings.save_changes),
                    onClick = { },
                    modifier = Modifier.fillMaxWidth()
                )


            }


            Spacer(height = BaseTheme.dimens.dp16)

            CardContainer(
                horizontal = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(Strings.change_password),
                    style = BaseTheme.style.s16Medium,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(height = BaseTheme.dimens.dp12)

                PasswordTextField(
                    value = TextFieldValue(),
                    onValueChange = {

                    },
                )


            }


        }
    }
}


@DefaultPreview
@Composable
private fun ProfileContentPreview() {

    ProfileContent(
        state = ProfileContract.State(),
        postIntent = {}
    )
}

