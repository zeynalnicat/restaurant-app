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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme

enum class CloseOrderSliderAnchor { Start, End }

object CloseOrderSliderThumbDefaults {
    val Size = 40.dp
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CloseOrderSliderTrack(
    swipeState: AnchoredDraggableState<CloseOrderSliderAnchor>,
    swipeFraction: Float,
    enabled: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable (BoxScope.() -> Unit),
) {
    val density = LocalDensity.current
    val horizontalPadding = BaseTheme.dimens.dp10
    val palette = BaseTheme.palette

    val backgroundColor = remember(swipeFraction, palette) {
        calculateTrackColor(swipeFraction, palette.green600, palette.green700)
    }

    Box(
        modifier = modifier
            .onSizeChanged { size ->
                val endOfTrackPx = with(density) {
                    (size.width - (2 * horizontalPadding.toPx() + CloseOrderSliderThumbDefaults.Size.toPx()))
                }
                swipeState.updateAnchors(
                    DraggableAnchors {
                        CloseOrderSliderAnchor.Start at 0f
                        CloseOrderSliderAnchor.End at endOfTrackPx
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

fun calculateTrackColor(swipeFraction: Float, startColor: Color, endColor: Color): Color {
    return lerp(startColor, endColor, swipeFraction)
}

@OptIn(ExperimentalFoundationApi::class)
@DefaultPreview
@Composable
fun CloseOrderSliderTrackPreview() {
    val swipeState = remember {
        AnchoredDraggableState(
            initialValue = CloseOrderSliderAnchor.Start,
            positionalThreshold = { it * 0.5f },
            velocityThreshold = { 0f },
            snapAnimationSpec = androidx.compose.animation.core.tween(),
            decayAnimationSpec = androidx.compose.animation.core.exponentialDecay(),
        )
    }
    CloseOrderSliderTrack(
        swipeState = swipeState,
        swipeFraction = 0f,
        enabled = true,
    ) {
        Box(
            modifier = Modifier
                .size(CloseOrderSliderThumbDefaults.Size)
                .background(Color.White, androidx.compose.foundation.shape.CircleShape)
        )
    }
}
