package com.example.greentasty.uikit.foundation.theme

import androidx.compose.ui.graphics.Color
import com.example.greentasty.uikit.foundation.palette.Palette

class LightTheme: BaseTheme() {


    override val palette: Palette
        get() = Palette(
            neutral0 = Color(0xFFFFFFFF),
            neutral100 = Color(0xFFF7F7F7),
            neutral200 = Color(0xFFDADADA),
            neutral400 = Color(0xFF898989),
            neutral600 = Color(0xFF575757),
            neutral900 = Color(0xFF232323),
            green100 = Color(0xFFE9FFEA),
            green200 = Color(0xFF00AD0C),
            green300 = Color(0xFF008209),
            green400 = Color(0xFF006907),
            blue100 = Color(0xFFDEE9FF),
            blue400 = Color(0xFF0E53E9),
            orange100 = Color(0xFFFFF2D4),
            orange400 = Color(0xFFFFAE00),
            red100 = Color(0xFFFCE9ED),
            red400 = Color(0xFFB70B0B)

        )

}