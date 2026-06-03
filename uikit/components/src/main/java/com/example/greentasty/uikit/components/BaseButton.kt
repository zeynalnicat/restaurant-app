package com.example.greentasty.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: ButtonStyle = ButtonStyle.Primary,
    enabled: Boolean = true,
) {

    val shape = RoundedCornerShape(BaseTheme.dimens.dp8)

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val containerColor = if (isPressed) {
        style.pressedColor
    } else {
        style.containerColor
    }

    Button(
        onClick = onClick,
        interactionSource = interactionSource,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = style.contentColor,
        ),
        modifier = modifier
            .border(width = BaseTheme.dimens.dp1, color = style.borderColor, shape = shape)
            .background(style.containerColor, shape = shape),
        enabled = enabled
    ) {
        Text(
            text = text,
            style = BaseTheme.style.s14SemiBold,
            color = style.contentColor
        )
    }


}


@DefaultPreview
@Composable
private fun BaseButtonPrimaryPreview() {

    BaseButton(
        onClick = {},
        text = "Button",
        style = ButtonStyle.Primary,
        enabled = true
    )
}

@DefaultPreview
@Composable
private fun BaseButtonSecondaryPreview() {

    BaseButton(
        onClick = {},
        text = "Button",
        style = ButtonStyle.Secondary,
        enabled = true
    )
}

