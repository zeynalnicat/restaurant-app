package com.example.greentasty

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import com.example.greentasty.core.common.ComposableProvider
import com.example.greentasty.ui.RootView
import com.example.greentasty.uikit.components.providers.BaseThemeProvider
import com.example.greentasty.uikit.components.providers.MultiProvider
import com.example.greentasty.uikit.components.providers.NavigationProvider
import com.example.greentasty.uikit.foundation.constants.ThemeMode
import com.example.greentasty.uikit.foundation.theme.LocalPalette


@Composable
fun App() {
    val navController = rememberNavController()
    val themeMode = if (isSystemInDarkTheme()) ThemeMode.DARK else ThemeMode.LIGHT

    val themeProvider = remember(themeMode) { BaseThemeProvider(themeMode) }
    val navigationProvider = remember(navController) { NavigationProvider(navController) }

    val providers: List<ComposableProvider> = remember {
        listOf(themeProvider, navigationProvider)
    }

    MultiProvider(
        providers = providers
    ) {
        RootView()
    }


}