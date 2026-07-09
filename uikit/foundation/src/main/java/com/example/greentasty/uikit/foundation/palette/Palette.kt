package com.example.greentasty.uikit.foundation.palette

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

data class Palette(

    val homeGradient: Brush,
    val homeRadialGradient: Brush,

    val neutral0: Color,
    val neutral100: Color,
    val neutral200: Color,
    val neutral400: Color,
    val neutral600: Color,
    val neutral900: Color,
    val neutral950: Color,

    val green100: Color,
    val green200: Color,
    val green300: Color,
    val green400: Color,
    val green500: Color,
    val green600: Color,
    val green700: Color,

    val reservationsGradient: Brush,

    val blue100: Color,
    val blue400: Color,

    val orange100: Color,
    val orange400: Color,

    val red100: Color,
    val red400: Color,
    val label: Color,
    val badgeColor: Color,
    val badgeBorder: Color,
    val badgeText: Color,
)