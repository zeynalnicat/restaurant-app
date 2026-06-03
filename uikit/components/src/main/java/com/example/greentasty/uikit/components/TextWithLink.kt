package com.example.greentasty.uikit.components

import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun TextWithLink(
    text: String,
    modifier: Modifier = Modifier,
    action: () -> Unit = {},
) {
    Text(
        modifier = modifier.clickable(
            onClick = action
        ),
        text = buildAnnotatedString {
            withStyle(
                style = BaseTheme.style.span12LightBlue
            ) {
                append(text)
            }


        }
    )

}