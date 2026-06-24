package com.example.greentasty.feature.dashboard.shared.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.greentasty.feature.dashboard.shared.domain.DishState
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun DishStatusContainer(
    status: DishState,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(BaseTheme.dimens.dp8)),
        color = when (status) {
            DishState.ON_STOP -> BaseTheme.palette.red100
            DishState.ACTIVE -> BaseTheme.palette.green100
        }
    ) {
        BaseText(
            modifier = Modifier.padding(
                horizontal = BaseTheme.dimens.dp12
            ),
            text = status.title,
            style = BaseTheme.style.s12Regular,
        )

    }
}