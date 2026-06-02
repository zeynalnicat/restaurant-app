package com.example.greentasty.uikit.components.providers

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.greentasty.core.common.ComposableProvider
import com.example.greentasty.uikit.foundation.constants.ThemeMode
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.greentasty.uikit.foundation.theme.LocalPalette

class BaseThemeProvider(
    val themeMode: ThemeMode,
): ComposableProvider {


    @Composable
    override fun Content(content: @Composable (() -> Unit)) {
        val themeData = when (themeMode) {
            ThemeMode.LIGHT -> BaseTheme.light

            ThemeMode.DARK -> BaseTheme.dark

            ThemeMode.SYSTEM -> if (isSystemInDarkTheme()) {
                BaseTheme.dark
            } else {
                BaseTheme.light
            }
        }

        CompositionLocalProvider(
            LocalPalette provides themeData.palette
        ){
            content()
        }


    }

}
