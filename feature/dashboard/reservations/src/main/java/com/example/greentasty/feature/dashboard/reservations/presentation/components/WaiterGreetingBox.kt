package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun WaiterGreetingBox(
    modifier: Modifier = Modifier,
    title: String,
    role: String
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = BaseTheme.palette.reservationsGradient,
                shape = RoundedCornerShape(BaseTheme.dimens.dp12)
            )
            .padding(BaseTheme.dimens.dp12),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp2),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = title,
                style = BaseTheme.style.s16SemiBold,
                color = BaseTheme.palette.neutral0
            )
            Text(
                text = role,
                style = BaseTheme.style.s12Regular,
                color = BaseTheme.palette.neutral100
            )
        }
        Icon(
            modifier = Modifier.size(BaseTheme.dimens.dp32),
            imageVector = ImageVector.vectorResource(Drawables.logo),
            tint = BaseTheme.palette.neutral200,
            contentDescription = null
        )
    }
}

@DefaultPreview
@Composable
private fun WaiterGreetingBoxPreview() {
    WaiterGreetingBox(
        title = "Sir Alex Ferguson",
        role = "Waiter"
    )
}
