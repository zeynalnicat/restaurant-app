package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun CloseOrderSliderThumb(
    isLoading: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(BaseTheme.dimens.dp40)
            .background(color = BaseTheme.palette.neutral0, shape = CircleShape),
        contentAlignment = Alignment.Center
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.padding(BaseTheme.dimens.dp2),
                color = BaseTheme.palette.green600,
                strokeWidth = BaseTheme.dimens.dp2
            )
        } else {
            Icon(
                imageVector = ImageVector.vectorResource(Drawables.icon_arrow_forward),
                modifier = Modifier.aspectRatio(2f),
                contentDescription = null,
                tint = BaseTheme.palette.green600
            )
        }
    }
}

@DefaultPreview
@Composable
fun CloseOrderSliderThumbPreview() {
    androidx.compose.foundation.layout.Column(
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp),
        modifier = Modifier
            .background(color = Color.Gray)
            .padding(16.dp)
    ) {
        CloseOrderSliderThumb(isLoading = false)
        CloseOrderSliderThumb(isLoading = true)
    }
}
