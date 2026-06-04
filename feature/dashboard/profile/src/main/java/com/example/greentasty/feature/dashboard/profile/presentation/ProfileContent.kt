package com.example.greentasty.feature.dashboard.profile.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.CardContainer
import com.example.greentasty.uikit.components.ProfileAvatar
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ProfileContent(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit
) {
    Box(
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxWidth()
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
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Hello")  // To be implemented

                Spacer(BaseTheme.dimens.dp16)

                ProfileAvatar(
                    uri = null
                )

            }

        }
    }
}
