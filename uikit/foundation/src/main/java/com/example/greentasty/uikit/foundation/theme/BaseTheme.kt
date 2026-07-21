package com.example.greentasty.uikit.foundation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import com.example.greentasty.uikit.foundation.constants.Dimens
import com.example.greentasty.uikit.foundation.palette.Palette

abstract class BaseTheme {
    abstract val palette: Palette

    companion object {
        val light = LightTheme()
        val dark = DarkTheme()

        val palette: Palette
            @Composable get() {
                return LocalPalette.current ?: if (isSystemInDarkTheme()) dark.palette else light.palette
            }


        val style = StyleManager
        val dimens = Dimens

    }
}

val LocalPalette = staticCompositionLocalOf<Palette?> { null }