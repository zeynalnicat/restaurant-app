package com.example.greentasty.feature.dashboard.profile.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileContract
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.base.BaseTextField
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun AccountEmailSection(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit

) {

    val page = rememberSaveable { mutableIntStateOf(0) }

    CardContainer(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {



            AnimatedVisibility(
                visible = page.intValue == 0,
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
                            append(state.profile.email)
                        }
                    )

                    Spacer(BaseTheme.dimens.dp16)

                    BaseTextField(
                        value = state.newEmail,
                        onValueChange = {
                            postIntent(ProfileContract.Intent.ChangeEmail(it))
                        },
                        placeholder = stringResource(Strings.profile_enter_email),
                        label = stringResource(Strings.profile_new_email),
                        modifier = Modifier.fillMaxWidth(),
                        subLabel = stringResource(Strings.auth_login_email_placeholder)
                    )

                    Spacer(BaseTheme.dimens.dp16)

                    BaseButton(
                        text = stringResource(Strings.profile_send_code),
                        onClick = {
                            page.intValue = 1
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            AnimatedVisibility(
                visible = page.intValue == 1,
            ){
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
                        modifier = Modifier.fillMaxWidth(),
                        value = state.code,
                        onValueChange = {
                            postIntent(ProfileContract.Intent.ChangeCode(it))
                        },
                        placeholder = stringResource(Strings.profile_enter_verification),
                        label = stringResource(Strings.profile_verification_code),
                    )

                    Spacer(BaseTheme.dimens.dp4)

                    BaseText(
                        text = stringResource(Strings.profile_not_received, 30),
                        style = BaseTheme.style.s12Regular
                    )

                    Spacer(BaseTheme.dimens.dp12)

                    BaseButton(
                        text = stringResource(Strings.profile_save_changes),
                        onClick = {},
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(BaseTheme.dimens.dp8)

                    BaseButton(
                        text = stringResource(Strings.profile_back),
                        style = ButtonStyle.Secondary,
                        onClick = {
                            page.intValue = 0
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}