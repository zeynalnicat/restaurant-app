package com.example.greentasty.uikit.components.providers

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavHostController
import com.example.greentasty.core.common.ComposableProvider

class NavigationProvider(
     val navController: NavHostController,
) : ComposableProvider {


    @Composable
    override fun Content(content: @Composable (() -> Unit)) {
        CompositionLocalProvider(
            LocalNavigation provides this
        ) {
            content()
        }
    }
}

val LocalNavigation = staticCompositionLocalOf<NavigationProvider> {
    error("NavigationProvider not provided")
}

