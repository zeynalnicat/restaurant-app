package com.example.greentasty.uikit.foundation.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import com.example.greentasty.uikit.foundation.constants.Dimens
import com.example.greentasty.uikit.foundation.palette.Palette

abstract class BaseTheme {
    abstract val palette: Palette

    companion object {
        val light = LightTheme()
        val dark = DarkTheme()

        val palette: Palette
            @Composable get() {
                return LocalPalette.current
            }


        val style = StyleManager
        val dimens = Dimens

    }
}

val LocalPalette = compositionLocalOf{ BaseTheme.light.palette }