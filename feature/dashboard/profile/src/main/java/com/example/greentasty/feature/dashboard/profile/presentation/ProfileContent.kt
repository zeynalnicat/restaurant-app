package com.example.greentasty.feature.dashboard.profile.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.model.AuthProvider
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.presentation.components.AccountEmailSection
import com.example.greentasty.feature.dashboard.profile.presentation.components.AccountInfoSection
import com.example.greentasty.feature.dashboard.profile.presentation.components.AccountPasswordSection
import com.example.greentasty.feature.dashboard.profile.presentation.components.DarkModeToggle
import com.example.greentasty.feature.dashboard.profile.presentation.components.LanguageSection
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.components.providers.LocalAccountInfo
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ProfileContent(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit
) {

    val scrollState = rememberScrollState()
    val accountInfo = LocalAccountInfo.current

    LaunchedEffect(Unit) {
        postIntent(ProfileContract.Intent.GetProfile)
        postIntent(ProfileContract.Intent.GetSelectedLanguage)
        postIntent(ProfileContract.Intent.GetSelectedTheme)
    }

    Box(
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxWidth()
            .verticalScroll(scrollState)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BaseTheme.dimens.dp16)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BaseText(
                    text = stringResource(Strings.profile_title),
                    style = BaseTheme.style.s32Medium
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp16)
                ) {


                    DarkModeToggle(
                        themeMode = state.themeMode,
                        onToggle = {
                            postIntent(ProfileContract.Intent.ChangeThemeMode(it))
                        }
                    )

                    LanguageSection(
                        selected = state.selectedLanguage,
                        onLanguageSelected = {
                            postIntent(ProfileContract.Intent.LanguageChanged(it))
                        }
                    )
                }


            }


            Spacer(BaseTheme.dimens.dp16)


            AccountInfoSection(
                state = state,
                postIntent = postIntent
            )

            Spacer(height = BaseTheme.dimens.dp16)

            if (accountInfo.authProvider == AuthProvider.LOCAL) {
                AccountPasswordSection(
                    state = state,
                    postIntent = postIntent
                )

                Spacer(height = BaseTheme.dimens.dp16)

                AccountEmailSection(
                    state = state,
                    postIntent = postIntent
                )


                Spacer(BaseTheme.dimens.dp16)
            }

            BaseButton(
                text = stringResource(Strings.profile_sign_out),
                style = ButtonStyle.Secondary,
                onClick = {
                    postIntent(ProfileContract.Intent.SignOut)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("signOutButton")
            )


        }
    }
}


@DefaultPreview
@Composable
private fun ProfileContentPreview() {

    ProfileContent(
        state = ProfileContract.State().copy(profile = ProfileModel.MOCK),
        postIntent = {}
    )
}

