package com.example.greentasty.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.uikit.components.base.BaseText
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun ErrorContainer(
    message: String,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(BaseTheme.dimens.dp40)
    val maxWidth = LocalConfiguration.current.screenWidthDp.dp * 0.9f

    Row(
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp8),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .widthIn(max = maxWidth)
            .background(BaseTheme.palette.red400, shape)
            .clip(shape)
            .clickable { onDismiss() }
            .pointerInput(onDismiss) {
                var upDrag = 0f
                detectVerticalDragGestures(
                    onDragStart = { upDrag = 0f },
                    onDragCancel = { upDrag = 0f },
                    onDragEnd = {
                        if (upDrag > 80f) onDismiss()
                        upDrag = 0f
                    },
                    onVerticalDrag = { change, dragAmount ->
                        if (dragAmount < 0) {
                            upDrag -= dragAmount
                            change.consume()
                        }
                    }
                )
            }
            .padding(horizontal = BaseTheme.dimens.dp16, vertical = BaseTheme.dimens.dp12)
    ) {
        Icon(
            painter = painterResource(Drawables.icon_cancel),
            contentDescription = null,
            tint = BaseTheme.palette.neutral0,
            modifier = Modifier.size(BaseTheme.dimens.dp24)
        )
        BaseText(
            text = message,
            maxLines = 2,
            style = BaseTheme.style.s14Medium.copy(color = BaseTheme.palette.neutral0)
        )
    }
}

@DefaultPreview
@Composable
private fun ErrorContainerPreview() {
    ErrorContainer(
        message = AppErrors.noTablesAvailable.asString(),
        onDismiss = {}
    )
}
