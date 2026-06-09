package com.example.greentasty.feature.dashboard.home.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.components.base.BaseButton
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun HomeHeader(
    navigateMenu: () -> Unit
) {


    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = BaseTheme.palette.homeGradient
                )
                .background(
                    brush = BaseTheme.palette.homeRadialGradient
                )
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp12),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = BaseTheme.dimens.dp16)
            ) {
                Spacer(BaseTheme.dimens.dp16)

                Text(
                    text = stringResource(Strings.app_name),
                    style = BaseTheme.style.s32Medium.copy(
                        color = BaseTheme.palette.green200
                    )
                )

                Text(
                    text = stringResource(Strings.home_description),
                    style = BaseTheme.style.s14Regular.copy(
                        color = BaseTheme.palette.neutral0
                    )
                )

                Text(
                    text = stringResource(Strings.home_description2),
                    style = BaseTheme.style.s14Regular.copy(
                        color = BaseTheme.palette.neutral0
                    )
                )

                BaseButton(
                    text = stringResource(Strings.home_view_menu),
                    modifier = Modifier.fillMaxWidth(),
                    onClick = navigateMenu
                )


            }
        }

        Image(
            painter = painterResource(Drawables.home_background),
            modifier = Modifier.fillMaxWidth(),
            contentDescription = null,
            contentScale = ContentScale.FillWidth
        )
    }
}