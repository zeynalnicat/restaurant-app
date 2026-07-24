package com.example.greentasty.uikit.foundation.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.sp
import com.example.greentasty.uikit.foundation.constants.Fonts

object StyleManager {

    val fontPopPin = FontFamily(
        Font(Fonts.poppins_regular, FontWeight.W400),
        Font(Fonts.poppins_italic, style = FontStyle.Italic),
        Font(Fonts.poppins_medium, FontWeight.W500),
        Font(Fonts.poppins_semibold, FontWeight.W600),
        Font(Fonts.poppins_thin, FontWeight.W300),
        Font(Fonts.poppins_light, FontWeight.W200),
        Font(Fonts.poppins_bold, FontWeight.W700),
        Font(Fonts.poppins_bold_italic, FontWeight.W700, style = FontStyle.Italic),
    )


    val s14Error: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            fontSize = BaseTheme.dimens.sp14,
            fontWeight = FontWeight.W400,
            lineHeight = 24.sp,
            color = BaseTheme.palette.red400
        )

    val s12Regular: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 16.sp,
            fontSize = 12.sp,
            fontWeight = FontWeight.Companion.W400,
        )

    val s12Medium: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 12.sp,
            fontWeight = FontWeight.Companion.W500,

            )

    val s12Light: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 12.sp,
            fontWeight = FontWeight.W300,
        )

    val s14Regular: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 14.sp,
            fontWeight = FontWeight.Companion.W400,
            color = BaseTheme.palette.neutral900
            )

    val s14Medium: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 14.sp,
            fontWeight = FontWeight.Companion.W500,
            color = BaseTheme.palette.neutral900
        )

    val s14SemiBold: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 14.sp,
            fontWeight = FontWeight.Companion.W600,
            color = BaseTheme.palette.neutral900
        )

    val s16Regular: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 16.sp,
            fontWeight = FontWeight.Companion.W400,
            color = BaseTheme.palette.neutral900
        )

    val s16Medium: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 16.sp,
            fontWeight = FontWeight.Companion.W500,
            color = BaseTheme.palette.neutral900
        )

    val s16SemiBold: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 16.sp,
            fontWeight = FontWeight.Companion.W600,
            color = BaseTheme.palette.neutral900
        )


    val s18SemiBold: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 18.sp,
            fontWeight = FontWeight.Companion.W600,
            color = BaseTheme.palette.neutral900
        )

    val s20Medium: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 20.sp,
            fontWeight = FontWeight.Companion.W500,
            color = BaseTheme.palette.neutral900
        )

    val s32Medium: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 40.sp,
            fontSize = 32.sp,
            fontWeight = FontWeight.Companion.W500,
            color = BaseTheme.palette.neutral900
        )


    val s36Medium : TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 40.sp,
            fontSize = 36.sp,
            fontWeight = FontWeight.Companion.W500,
            color = BaseTheme.palette.neutral900
        )


    val s20SemiBold: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 20.sp,
            fontWeight = FontWeight.Companion.W600,

            )

    val s24Medium: TextStyle
        @Composable get() = TextStyle(
            fontFamily = fontPopPin,
            lineHeight = 24.sp,
            fontSize = 24.sp,
            fontWeight = FontWeight.Companion.W500,
            color = BaseTheme.palette.neutral900
        )


    val span12Light: SpanStyle
        @Composable get() = SpanStyle(
            fontFamily = fontPopPin,
            color = BaseTheme.palette.neutral900,
            fontSize = BaseTheme.dimens.sp12,
            fontWeight = FontWeight.W300

        )

    val span12BoldBlue: SpanStyle
        @Composable get() = SpanStyle(
            fontFamily = fontPopPin,
            color = BaseTheme.palette.blue400,
            fontSize = BaseTheme.dimens.sp12,
            fontWeight = FontWeight.W700,
            textDecoration = TextDecoration.Underline
        )


    val span40BoldGreen: SpanStyle
        @Composable get() = SpanStyle(
            fontFamily = fontPopPin,
            color = BaseTheme.palette.green200,
            fontSize = BaseTheme.dimens.sp40,
            fontWeight = FontWeight.W700

        )


    val span40BoldBlack: SpanStyle
        @Composable get() = SpanStyle(
            fontFamily = fontPopPin,
            color = BaseTheme.palette.neutral900,
            fontSize = BaseTheme.dimens.sp40,
            fontWeight = FontWeight.W700

        )
}