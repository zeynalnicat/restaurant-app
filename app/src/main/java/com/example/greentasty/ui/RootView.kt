package com.example.greentasty.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import AppRoute
import androidx.compose.ui.res.stringResource
import com.example.greentasty.navigation.BottomTabs
import com.example.greentasty.navigation.MainRoutes
import com.example.greentasty.uikit.components.BaseScaffold
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.foundation.theme.BaseTheme

@Composable
fun RootView() {

    val navController = LocalNavigation.current.navController


    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    val hiddenRoutes = listOf(
        AppRoute.Login::class.qualifiedName,
        AppRoute.Splash::class.qualifiedName
    )

    BaseScaffold(
        rootScaffold = true,
        bottomBar = {
            if (currentRoute !in hiddenRoutes) {

                Surface(
                    color = BaseTheme.palette.neutral200,
                    tonalElevation = 0.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {

                    NavigationBar(
                        tonalElevation = 0.dp,
                        containerColor = BaseTheme.palette.neutral200,
                    ) {
                        BottomTabs.entries.forEach { route ->
                            val isSelected =
                                currentRoute == route.route::class.qualifiedName

                            NavigationBarItem(
                                selected = isSelected,
                                onClick = {
                                    if (!isSelected) {
                                        navController.navigate(route.route)
                                    }
                                },
                                icon = {
                                    androidx.compose.material3.Icon(
                                        contentDescription = stringResource(route.titleRes) ,
                                        painter = painterResource(route.icon),
                                        tint = if (isSelected)
                                            BaseTheme.palette.green200
                                        else
                                            BaseTheme.palette.neutral600
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(route.titleRes),
                                        style = BaseTheme.style.s12Medium.copy(
                                            color = if (isSelected)
                                                BaseTheme.palette.green200
                                            else BaseTheme.palette.neutral600
                                        )
                                    )
                                },
                                alwaysShowLabel = true,
                                colors = NavigationBarItemDefaults.colors(
                                    indicatorColor = Color.Transparent,
                                )
                            )
                        }
                    }
                }
            }
        }
    ) {
        MainRoutes(navController = navController)
    }

}
