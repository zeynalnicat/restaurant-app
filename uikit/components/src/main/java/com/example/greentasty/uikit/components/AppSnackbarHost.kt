package com.example.greentasty.uikit.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import kotlinx.coroutines.launch

private sealed interface SnackbarContent {
    data class Error(val message: String) : SnackbarContent
    data class Success(val message: String) : SnackbarContent
}

@Composable
fun AppSnackbarHost(
    error: String?,
    success: String?,
    onDismissError: () -> Unit,
    onDismissSuccess: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // Error takes priority; at most one snackbar is ever visible.
    val targetContent: SnackbarContent? = when {
        error != null -> SnackbarContent.Error(error)
        success != null -> SnackbarContent.Success(success)
        else -> null
    }

    var displayedContent by remember { mutableStateOf<SnackbarContent?>(null) }
    val slideProgress = remember { Animatable(-1f) } // -1 = above screen, 0 = final position
    val snackAlpha = remember { Animatable(0f) }

    LaunchedEffect(targetContent) {
        when {
            targetContent == null -> {
                launch { slideProgress.animateTo(-1f, tween(200, easing = FastOutLinearInEasing)) }
                snackAlpha.animateTo(0f, tween(200, easing = FastOutLinearInEasing))
                displayedContent = null
            }
            displayedContent == null -> {
                slideProgress.snapTo(-1f)
                snackAlpha.snapTo(0f)
                displayedContent = targetContent
                launch { slideProgress.animateTo(0f, tween(250, easing = LinearOutSlowInEasing)) }
                snackAlpha.animateTo(1f, tween(250, easing = LinearOutSlowInEasing))
            }
            else -> {
                // Replace: fast exit (120 ms) then normal enter (250 ms)
                launch { slideProgress.animateTo(-1f, tween(120, easing = FastOutLinearInEasing)) }
                snackAlpha.animateTo(0f, tween(120, easing = FastOutLinearInEasing))
                slideProgress.snapTo(-1f)
                snackAlpha.snapTo(0f)
                displayedContent = targetContent
                launch { slideProgress.animateTo(0f, tween(250, easing = LinearOutSlowInEasing)) }
                snackAlpha.animateTo(1f, tween(250, easing = LinearOutSlowInEasing))
            }
        }
    }

    val content = displayedContent
    if (content != null || snackAlpha.value > 0f) {
        Box(
            modifier = modifier.graphicsLayer {
                translationY = slideProgress.value * size.height
                this.alpha = snackAlpha.value
            }
        ) {
            if (content != null) {
                when (content) {
                    is SnackbarContent.Error -> ErrorContainer(
                        message = content.message,
                        onDismiss = onDismissError,
                    )
                    is SnackbarContent.Success -> SuccessContainer(
                        message = content.message,
                        onDismiss = onDismissSuccess,
                    )
                }
            }
        }
    }
}
