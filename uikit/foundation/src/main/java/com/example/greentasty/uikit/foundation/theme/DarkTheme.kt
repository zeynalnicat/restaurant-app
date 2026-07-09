package com.example.greentasty.uikit.foundation.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.greentasty.uikit.foundation.palette.Palette

class DarkTheme : BaseTheme() {
    override val palette: Palette
        get() = Palette(
            neutral0 = Color(0xFF121212),
            neutral100 = Color(0xFF1C1C1C),
            neutral200 = Color(0xFF2E2E2E),
            neutral400 = Color(0xFF8A8A8A),
            neutral600 = Color(0xFFB0B0B0),
            neutral900 = Color(0xFFE8E8E8),
            neutral950 = Color(0xFFF7F5F6),
            green100 = Color(0xFF0F2410),
            green200 = Color(0xFF17C924),
            green300 = Color(0xFF2CE23A),
            green400 = Color(0xFF4CF058),
            green500 = Color(0xFF6FDB55),
            green600 = Color(0xFF639922),
            green700 = Color(0xFF27500A),
            blue100 = Color(0xFF14203D),
            blue400 = Color(0xFF5C8CFF),
            orange100 = Color(0xFF3D3116),
            orange400 = Color(0xFFFFC24D),
            red100 = Color(0xFF3A1A1F),
            red400 = Color(0xFFFF5C5C),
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
            label = Color(0xE8E8E399),
            badgeColor = Color(0xFFDCCB31),
            badgeText = Color(0xFF100F0E),
            badgeBorder = Color(0xFFDCCB31),

        )


}

