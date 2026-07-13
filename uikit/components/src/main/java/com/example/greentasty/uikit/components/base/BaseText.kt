package com.example.greentasty.uikit.components.base

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import com.example.greentasty.core.common.UiText
import com.example.greentasty.uikit.foundation.theme.BaseTheme


@Composable
fun BaseText(
    text: String,
    modifier: Modifier = Modifier,
    overflow: TextOverflow = TextOverflow.Ellipsis,
    style: TextStyle = BaseTheme.style.s14Regular,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign  = TextAlign.Start,
    minLines: Int = 1,
    maxLines: Int = Int.MAX_VALUE,
    color: Color = BaseTheme.palette.neutral900

) {

    Text(
        modifier = modifier,
        overflow = overflow,
        textDecoration = textDecoration,
        text = text,
        maxLines = maxLines,
        textAlign = textAlign,
        minLines = minLines,
        style = style,
        color = color,


        )
}

@Composable
fun BaseText(
    text: UiText,
    modifier: Modifier = Modifier,
    overflow: TextOverflow = TextOverflow.Ellipsis,
    style: TextStyle = BaseTheme.style.s14Regular,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign = TextAlign.Start,
    minLines: Int = 1,
    maxLines: Int = Int.MAX_VALUE,
    color: Color = BaseTheme.palette.neutral900

) {

    BaseText(
        modifier = modifier,
        overflow = overflow,
        textDecoration = textDecoration,
        text = text.asString(),
        maxLines = maxLines,
        textAlign = textAlign,
        minLines = minLines,
        style = style,
        color = color,
    )
}


@Composable
fun BaseText(
    text: AnnotatedString,
    modifier: Modifier = Modifier,
    overflow: TextOverflow = TextOverflow.Ellipsis,
    style: TextStyle = BaseTheme.style.s14Regular,
    textDecoration: TextDecoration? = null,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    color: Color = BaseTheme.palette.neutral900

) {

    Text(
        modifier = modifier,
        overflow = overflow,
        textDecoration = textDecoration,
        text = text,
        maxLines = maxLines,
        minLines = minLines,
        style = style,
        color = color,


        )
}
