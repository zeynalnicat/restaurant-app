package com.example.greentasty.feature.dashboard.menu.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.base.BaseAppBar
import com.example.greentasty.uikit.components.base.BaseIconButton
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun MenuAppBar(
    navigateBack: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(BaseTheme.dimens.menu_header_image),
    ) {


        Image(
            painter = painterResource(Drawables.menu_header_background),
            modifier = Modifier.fillMaxSize(),
            contentDescription = "",
            contentScale = ContentScale.FillBounds
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp16),
            modifier = Modifier
                .fillMaxWidth()
                .padding(BaseTheme.dimens.dp16)
        ) {
            BaseIconButton(
                modifier = Modifier.minimumInteractiveComponentSize(),
                iconRes = Drawables.icon_back
            ) {
                navigateBack()
            }

            Text(
                text = stringResource(Strings.home_menu),
                style = BaseTheme.style.s32Medium.copy(color = BaseTheme.palette.green200)
            )
        }
    }

}