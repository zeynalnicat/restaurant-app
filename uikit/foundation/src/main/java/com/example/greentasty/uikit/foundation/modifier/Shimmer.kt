package com.example.greentasty.uikit.foundation.modifier

import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.unit.IntSize
import com.example.greentasty.uikit.foundation.theme.BaseTheme

fun Modifier.shimmer(
    showShimmer: Boolean = true,
    targetValue: Float = 1000f
): Modifier = composed {
    if (!showShimmer) return@composed this

    var size by remember { mutableStateOf(IntSize.Zero) }
    val transition = rememberInfiniteTransition(label = "shimmer")
    val startOffsetX by transition.animateFloat(
        initialValue = -targetValue,
        targetValue = targetValue,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200)
        ),
        label = "shimmerOffsetX"
    )

    this
        .clip(RoundedCornerShape(BaseTheme.dimens.dp16))
        .background(
            brush = Brush.linearGradient(
                colors = listOf(
                    BaseTheme.palette.neutral200,
                    BaseTheme.palette.neutral100,
                    BaseTheme.palette.neutral200,
                ),
                start = Offset(startOffsetX, 0f),
                // ✅ Guard against zero size on first frame
                end = Offset(
                    startOffsetX + size.width.toFloat().coerceAtLeast(1f),
                    size.height.toFloat().coerceAtLeast(1f)
                )
            )
        )
        .onGloballyPositioned {
            size = it.size
        }
}