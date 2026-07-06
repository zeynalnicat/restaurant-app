package com.example.greentasty.uikit.foundation.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.greentasty.uikit.foundation.palette.Palette

class DarkTheme : BaseTheme() {
    override val palette: Palette
        get() = Palette(
            neutral0 = Color(0xFFFFFFFF),
            neutral100 = Color(0xFFF7F7F7),
            neutral200 = Color(0xFFDADADA),
            neutral400 = Color(0xFF898989),
            neutral600 = Color(0xFF575757),
            neutral900 = Color(0xFF232323),
            neutral950 = Color(0xFF231E22),
            green100 = Color(0xFFE9FFEA),
            green200 = Color(0xFF00AD0C),
            green300 = Color(0xFF008209),
            green400 = Color(0xFF006907),
            green500 = Color(0xFF33691E),
            green600 = Color(0xFF639922),
            green700 = Color(0xFF27500A),
            blue100 = Color(0xFFDEE9FF),
            blue400 = Color(0xFF0E53E9),
            orange100 = Color(0xFFFFF2D4),
            orange400 = Color(0xFFFFAE00),
            red100 = Color(0xFFFCE9ED),
            red400 = Color(0xFFB70B0B),
            homeGradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF000000),
                    Color(0xFF0A0A0B),
                    Color(0xFF141416),
                    Color(0xFF201E21)
                )
            ),
            homeRadialGradient = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF0A0A0B),
                    Color(0xFF141416),
                    Color(0xFF201E21)
                ),
                center = Offset.Unspecified,
                radius = Float.POSITIVE_INFINITY
            ),
            reservationsGradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF123815),
                    Color(0xFF1B4A20),
                    Color(0xFF215626)
                )
            ),
            label = Color(0xE8E8E399)

        )


}

