package com.example.greentasty.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.uikit.foundation.constants.DefaultPreview
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun ErrorMessageContainer(
    message: UiText,
    modifier: Modifier = Modifier
) {

    val shape = RoundedCornerShape(BaseTheme.dimens.dp8)

    Box(
        modifier = modifier
            .background(
                color = BaseTheme.palette.red100, shape = shape
            )
            .clip(shape)
    ) {

        Text(
            text = message.asString(),
            style = BaseTheme.style.s14Error,
            modifier = Modifier.padding(BaseTheme.dimens.dp8)
        )
    }

}

@Composable
fun ErrorMessageContainer(
    message: String,
    modifier: Modifier = Modifier
) {
    ErrorMessageContainer(
        message = UiText.DynamicString(message),
        modifier = modifier
    )
}


@DefaultPreview
@Composable
private fun ErrorMessageContainerPreview() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(BaseTheme.dimens.dp16)
    ) {
        ErrorMessageContainer(
            modifier = Modifier.fillMaxWidth(),
            message = AppErrors.accountLocked
        )
    }

}