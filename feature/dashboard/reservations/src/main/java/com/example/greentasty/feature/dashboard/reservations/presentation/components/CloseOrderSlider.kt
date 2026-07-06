package com.example.greentasty.feature.dashboard.reservations.presentation.components

import androidx.compose.animation.core.exponentialDecay
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.animateTo
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.greentasty.core.common.R
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.filter
import kotlin.math.roundToInt

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CloseOrderSlider(
    isLoading: Boolean,
    onUnlockRequested: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val hapticFeedback = LocalHapticFeedback.current
    val density = LocalDensity.current

    val swipeState = remember {
        AnchoredDraggableState(
            initialValue = if (isLoading) CloseOrderSliderAnchor.End else CloseOrderSliderAnchor.Start,
            positionalThreshold = { distance: Float -> distance * 0.8f },
            velocityThreshold = { with(density) { BaseTheme.dimens.dp120.toPx() } },
            snapAnimationSpec = tween(),
            decayAnimationSpec = exponentialDecay(),
            confirmValueChange = { true }
        )
    }

    LaunchedEffect(swipeState) {
        snapshotFlow { swipeState.currentValue }
            .drop(1) // skip initial emission
            .filter { it == CloseOrderSliderAnchor.End }
            .collect {
                hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
                onUnlockRequested()
            }
    }

    LaunchedEffect(isLoading) {
        val target = if (isLoading) CloseOrderSliderAnchor.End else CloseOrderSliderAnchor.Start
        if (swipeState.currentValue != target) {
            swipeState.animateTo(target)
        }
    }

    val swipeFraction by remember {
        derivedStateOf { calculateSwipeFraction(swipeState) }
    }

    CloseOrderSliderTrack(
        swipeState = swipeState,
        swipeFraction = swipeFraction,
        enabled = !isLoading,
        modifier = modifier,
    ) {
        CloseOrderSliderHint(
            text = stringResource(R.string.reservations_swipe_to_close_order),
            swipeFraction = swipeFraction,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = CloseOrderSliderThumbDefaults.Size + BaseTheme.dimens.dp8),
        )

        CloseOrderSliderThumb(
            isLoading = isLoading,
            modifier = Modifier.offset {
                IntOffset(swipeState.requireOffset().roundToInt(), 0)
            },
        )
    }
}

@Composable
fun CloseOrderSliderHint(
    text: String,
    swipeFraction: Float,
    modifier: Modifier = Modifier
) {
    val palette = BaseTheme.palette
    val hintTextColor = calculateHintTextColor(swipeFraction, palette.neutral0)

    Text(
        text = text,
        color = hintTextColor,
        modifier = modifier
    )
}

fun calculateHintTextColor(swipeFraction: Float, baseColor: Color): Color {
    val endOfFadeFraction = 0.35f
    val fraction = (swipeFraction / endOfFadeFraction).coerceIn(0f..1f)
    return lerp(baseColor, baseColor.copy(alpha = 0f), fraction)
}

@OptIn(ExperimentalFoundationApi::class)
fun calculateSwipeFraction(state: AnchoredDraggableState<CloseOrderSliderAnchor>): Float {
    val totalDistance = state.anchors.positionOf(CloseOrderSliderAnchor.End) -
            state.anchors.positionOf(CloseOrderSliderAnchor.Start)

    if (totalDistance == 0f) return 0f

    val currentOffset = state.offset.coerceIn(
        state.anchors.positionOf(CloseOrderSliderAnchor.Start),
        state.anchors.positionOf(CloseOrderSliderAnchor.End)
    )

    return (currentOffset - state.anchors.positionOf(CloseOrderSliderAnchor.Start)) / totalDistance
}

@DefaultPreview
@Composable
fun PreviewCloseOrderSlider() {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(16.dp)
    ) {
        CloseOrderSlider(
            isLoading = false,
            onUnlockRequested = {}
        )
        CloseOrderSlider(
            isLoading = true,
            onUnlockRequested = {}
        )
    }
}
