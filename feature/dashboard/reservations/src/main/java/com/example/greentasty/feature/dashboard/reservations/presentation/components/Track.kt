package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import com.example.greentasty.uikit.foundation.theme.BaseTheme

enum class Anchor { Start, End }
 object Thumb {
    val Size = 40.dp
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun Track(
    swipeState: AnchoredDraggableState<Anchor>,
    swipeFraction: Float,
    enabled: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable (BoxScope.() -> Unit),
) {
    val density = LocalDensity.current
    val horizontalPadding = BaseTheme.dimens.dp10

    val backgroundColor = remember(swipeFraction) {
        calculateTrackColor(swipeFraction)
    }

    Box(
        modifier = modifier
            .onSizeChanged { size ->
                val endOfTrackPx = with(density) {
                    size.width - (2 * horizontalPadding + Thumb.Size).toPx()
                }
                swipeState.updateAnchors(
                    DraggableAnchors {
                        Anchor.Start at 0f
                        Anchor.End at endOfTrackPx
                    }
                )
            }
            .height(BaseTheme.dimens.dp56)
            .fillMaxWidth()
            .anchoredDraggable(
                state = swipeState,
                orientation = Orientation.Horizontal,
                enabled = enabled,
            )
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(percent = 50),
            )
            .padding(
                horizontal = horizontalPadding,
                vertical = BaseTheme.dimens.dp8,
            ),
        content = content,
    )
}

val AlmostBlack = Color(0xFFB6B6B6)
val Yellow = Color(0xFFFFDB00)

fun calculateTrackColor(swipeFraction: Float): Color {
    val endOfColorChangeFraction = 0.4f
    val fraction = (swipeFraction / endOfColorChangeFraction).coerceIn(0f..1f)
    return lerp(AlmostBlack, Yellow, fraction)
}