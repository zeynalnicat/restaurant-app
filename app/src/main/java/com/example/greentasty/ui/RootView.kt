package com.example.greentasty.ui

import AppRoute
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.model.AccountInfo
import com.example.greentasty.navigation.BottomTabs
import com.example.greentasty.navigation.MainRoutes
import com.example.greentasty.uikit.components.ErrorContainer
import com.example.greentasty.uikit.components.SuccessContainer
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.providers.AccountProvider
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.components.rememberAuthGuard
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RootView() {

    val viewModel = koinViewModel<RootViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = LocalNavigation.current.navController

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    val hiddenRoutes = listOf(
        AppRoute.Login::class.qualifiedName,
        AppRoute.Splash::class.qualifiedName,
        AppRoute.Register::class.qualifiedName
    )

    val authGuard = rememberAuthGuard(navController)
    authGuard.AuthSheet()

    BaseScaffold(
        modifier = Modifier.navigationBarsPadding(),
        containerColor = BaseTheme.palette.neutral100,
        bottomBar = {
            if (currentRoute !in hiddenRoutes) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(BaseTheme.palette.neutral0)
                ) {

                    NavigationBar(
                        tonalElevation = BaseTheme.dimens.dp8,
                        modifier = Modifier.background(BaseTheme.palette.neutral0),
                        containerColor = BaseTheme.palette.neutral0,
                    ) {
                        BottomTabs.entries.forEach { route ->

                            val isSelected = if (route.graphRoutes.isEmpty()) {
                                currentRoute == route.route::class.qualifiedName
                            } else {
                                route.graphRoutes.any { graphRoute ->
                                    val baseRoute = graphRoute.qualifiedName ?: ""
                                    currentRoute?.startsWith(baseRoute) == true
                                }
                            }
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = {
                                    if (!isSelected) {
                                        val authenticatedRoutes = listOf(AppRoute.Profile,AppRoute.Reservations,AppRoute.Cart)
                                        if ( route.route in authenticatedRoutes &&
                                            state.role == AuthenticationRole.GUEST
                                        ) {
                                            authGuard.toggleShowSheet()
                                        } else {
                                            navController.navigate(route.route) {
                                                popUpTo<AppRoute.HomeGraph.Home> {
                                                    saveState = true   // saving backstack
                                                }
                                                launchSingleTop = true
                                                restoreState =
                                                    true  // restore backstack for target tab
                                            }
                                        }
                                    }
                                },
                                icon = {
                                    Icon(
                                        contentDescription = stringResource(route.titleRes),
                                        painter = painterResource(route.icon),
                                        tint = if (isSelected)
                                            BaseTheme.palette.green200
                                        else
                                            BaseTheme.palette.neutral600
                                    )
                                },
                                label = {
                                    Text(
                                        overflow = TextOverflow.Ellipsis,
                                        maxLines = 1,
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


        AccountProvider(
            accountInfo = AccountInfo(
                token = state.token,
                role = state.role,
            )
        ).Content {

            Box(
                modifier = Modifier.fillMaxSize()
            ) {

                MainRoutes(
                    isChecking = state.isChecking,
                    navController = navController
                )

                if (state.isLoading) {
                    LinearProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset(y = BaseTheme.dimens.dp28),
                        color = BaseTheme.palette.green200,
                        trackColor = BaseTheme.palette.neutral100
                    )
                }


                if (state.error != null) {
                    ErrorContainer(
                        modifier = Modifier
                            .width(BaseTheme.dimens.message_container_width)
                            .align(Alignment.TopCenter)
                            .offset(y = BaseTheme.dimens.dp28),
                        message = state.error!!,
                        onDismiss = { viewModel.onIntent(RootContract.Intent.ClearError) }

                    )
                }


                if (state.success != null) {
                    SuccessContainer(
                        modifier = Modifier
                            .width(BaseTheme.dimens.message_container_width)
                            .align(Alignment.TopCenter)
                            .offset(y = BaseTheme.dimens.dp28),
                        message = state.success!!,
                        onDismiss = { viewModel.onIntent(RootContract.Intent.ClearSuccess) }
                    )
                }


            }


        }


    }


}
