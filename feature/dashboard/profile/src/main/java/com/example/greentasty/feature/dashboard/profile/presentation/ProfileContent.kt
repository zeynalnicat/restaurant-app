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
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.presentation.components.AccountInfoSection
import com.example.greentasty.feature.dashboard.profile.presentation.components.AccountPasswordSection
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


            AccountInfoSection(
                state = state,
                postIntent = postIntent
            )

            Spacer(height = BaseTheme.dimens.dp16)

            AccountPasswordSection(
                state = state,
                postIntent = postIntent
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

