package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun IconText(
    iconRes: Int,
    text: String,
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8)
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = "",
            tint = BaseTheme.palette.green200,
            modifier = Modifier.size(BaseTheme.dimens.dp12)
        )
        BaseText(text = text, style = BaseTheme.style.s14Medium)
    }
}

@DefaultPreview
@Composable fun IconTextPreview(){
    IconText(
        iconRes = Drawables.logo,
        text = "Green"
    )
}