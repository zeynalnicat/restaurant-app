package com.example.greentasty.uikit.components.base

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import com.example.greentasty.uikit.components.ButtonStyle
import com.example.greentasty.uikit.components.Spacer
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: ButtonStyle = ButtonStyle.Companion.Primary,
    leadingIconRes: Int? = null,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    height: Dp = BaseTheme.dimens.dp48,
    contentPadding: PaddingValues = PaddingValues(
        horizontal = BaseTheme.dimens.dp12,
        vertical = BaseTheme.dimens.dp0
    ),
    shape: Shape = RoundedCornerShape(BaseTheme.dimens.dp8)
) {


    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val containerColor = when {
        !enabled -> style.disabledColor
        isPressed -> style.pressedColor
        else -> style.containerColor
    }

    val contentColor = if (enabled) {
        style.contentColor
    } else {
        BaseTheme.palette.neutral400
    }

    val borderColor = if (enabled) {
        style.borderColor
    } else {
        style.disabledColor
    }

    Button(
        onClick = { if (!isLoading) onClick() },
        enabled = enabled,
        shape = shape,
        interactionSource = interactionSource,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        contentPadding = contentPadding,
        border = BorderStroke(
            BaseTheme.dimens.dp1,
            borderColor
        ),
        modifier = modifier.height(height)
    ) {
        if (!isLoading) {
            leadingIconRes?.let {
                Image(
                    painter = painterResource(it),
                    contentDescription = "",
                    modifier = Modifier.size(BaseTheme.dimens.dp24)
                )
            }

            Spacer(
                BaseTheme.dimens.dp8
            )

            BaseText(
                text = text,
                style = BaseTheme.style.s14SemiBold,
                color = contentColor
            )
        } else {
            BaseCircularProgress(
                modifier = Modifier.size(BaseTheme.dimens.dp20).testTag("loadingIndicator")
            )
        }

    }


}


@DefaultPreview
@Composable
private fun BaseButtonPrimaryPreview() {

    BaseButton(
        onClick = {},
        text = "Button",
        style = ButtonStyle.Companion.Primary,
        enabled = true
    )
}

@DefaultPreview
@Composable
private fun BaseButtonPrimaryDisabledPreview() {

    BaseButton(
        onClick = {},
        text = "Button",
        style = ButtonStyle.Companion.Primary,
        enabled = false
    )
}

@DefaultPreview
@Composable
private fun BaseButtonSecondaryPreview() {

    BaseButton(
        onClick = {},
        text = "Button",
        style = ButtonStyle.Companion.Secondary,
        enabled = true
    )
}

@DefaultPreview
@Composable
private fun BaseButtonSecondaryDisabledPreview() {

    BaseButton(
        onClick = {},
        text = "Button",
        style = ButtonStyle.Companion.Secondary,
        enabled = false
    )
}

