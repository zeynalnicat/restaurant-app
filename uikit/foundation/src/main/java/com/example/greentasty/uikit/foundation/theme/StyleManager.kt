package com.example.greentasty.uikit.foundation.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.sp

object StyleManager {


    val s14Error: TextStyle
        @Composable get() = TextStyle(
            fontSize = BaseTheme.dimens.sp14,
            fontWeight = FontWeight.W300,
            lineHeight = BaseTheme.dimens.sp24,
            color = BaseTheme.palette.red400
        )

    val s12Regular: TextStyle
        @Composable get() = TextStyle(
            lineHeight = 14.sp,
            fontSize = 12.sp,
            fontWeight = FontWeight.Companion.W400,

            )

    val s12Medium: TextStyle
        @Composable get() = TextStyle(
            lineHeight = 14.sp,
            fontSize = 12.sp,
            fontWeight = FontWeight.Companion.W500,

            )

    val s14Regular: TextStyle
        @Composable get() = TextStyle(
            lineHeight = 16.sp,
            fontSize = 14.sp,
            fontWeight = FontWeight.Companion.W400,

            )

    val s14Medium: TextStyle
        @Composable get() = TextStyle(
            lineHeight = 16.sp,
            fontSize = 14.sp,
            fontWeight = FontWeight.Companion.W500,
        )

    val s14SemiBold: TextStyle
        @Composable get() = TextStyle(
            lineHeight = 16.sp,
            fontSize = 14.sp,
            fontWeight = FontWeight.Companion.W600,
        )

    val s16Regular: TextStyle
        @Composable get() = TextStyle(
            lineHeight = 20.sp,
            fontSize = 16.sp,
            fontWeight = FontWeight.Companion.W400,
        )

    val s16Medium: TextStyle
        @Composable get() = TextStyle(
            lineHeight = 20.sp,
            fontSize = 16.sp,
            fontWeight = FontWeight.Companion.W500,
        )

    val s16SemiBold: TextStyle
        @Composable get() = TextStyle(
            lineHeight = 20.sp,
            fontSize = 16.sp,
            fontWeight = FontWeight.Companion.W600,
        )

    val s20Medium: TextStyle
        @Composable get() = TextStyle(
            lineHeight = 24.sp,
            fontSize = 20.sp,
            fontWeight = FontWeight.Companion.W500,
        )

    val s20SemiBold: TextStyle
        @Composable get() = TextStyle(
            lineHeight = 24.sp,
            fontSize = 20.sp,
            fontWeight = FontWeight.Companion.W600,

            )


    val span12Light: SpanStyle
        @Composable get() = SpanStyle(
            color = BaseTheme.palette.neutral900,
            fontSize = BaseTheme.dimens.sp12,
            fontWeight = FontWeight.W300

        )

    val span12LightBlue: SpanStyle
        @Composable get() = SpanStyle(
            color = BaseTheme.palette.blue400,
            fontSize = BaseTheme.dimens.sp12,
            fontWeight = FontWeight.W300,
            textDecoration = TextDecoration.Underline
        )


    val span40BoldGreen: SpanStyle
        @Composable get() = SpanStyle(

            color = BaseTheme.palette.green200,
            fontSize = BaseTheme.dimens.sp40,
            fontWeight = FontWeight.W700

        )


    val span40BoldBlack: SpanStyle
        @Composable get() = SpanStyle(

            color = BaseTheme.palette.neutral900,
            fontSize = BaseTheme.dimens.sp40,
            fontWeight = FontWeight.W700

        )
}