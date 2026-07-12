package com.example.greentasty.ui

import AppRoute
import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.ComposableProvider
import com.example.greentasty.core.common.DeepLinkEvent
import com.example.greentasty.core.common.DeepLinkHandler
import com.example.greentasty.core.common.model.AccountInfo
import com.example.greentasty.navigation.BottomTabs
import com.example.greentasty.navigation.MainRoutes
import com.example.greentasty.uikit.components.ErrorContainer
import com.example.greentasty.uikit.components.SuccessContainer
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.providers.AccountProvider
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.components.providers.MultiProvider
import com.example.greentasty.uikit.components.rememberAuthGuard
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject

private val waiterTabs = setOf(BottomTabs.Home, BottomTabs.Reservations, BottomTabs.Profile)

@SuppressLint("RestrictedApi")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RootView() {

    val viewModel = koinViewModel<RootViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = LocalNavigation.current.navController

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    val hideBottomBar = currentBackStackEntry?.destination?.let { dest ->
        dest.hasRoute<AppRoute.Login>()
                || dest.hasRoute<AppRoute.Register>()
                || dest.hasRoute<AppRoute.Splash>()
                || dest.hasRoute<AppRoute.Menu>()
                || dest.hasRoute<AppRoute.Location>()
                || dest.hasRoute<AppRoute.ReservationsGraph.Cart>()
    } ?: false

    val visibleTabs = remember(state.role) {
        BottomTabs.entries.filter { state.role != AuthenticationRole.WAITER || it in waiterTabs }
    }

    val authGuard = rememberAuthGuard(navController)
    authGuard.AuthSheet()

    val deepLinkHandler: DeepLinkHandler = koinInject()

    LaunchedEffect(Unit) {
        deepLinkHandler.events.collect { event ->
            when (event) {
                is DeepLinkEvent.AnonymousFeedback -> {
                    navController.navigate(
                        AppRoute.Home(
                            anonymousFeedbackReservationId = event.reservationId,
                            anonymousFeedbackToken = event.token,
                        )
                    ) {
                        // Reset to Home tab, don't stack duplicates
                        popUpTo(AppRoute.HomeGraph) {
                            inclusive = false
                            saveState = true
                        }
                        launchSingleTop = true
                    }
                    deepLinkHandler.consumeEvent()
                }

                is DeepLinkEvent.Unknown -> {
                    // Ignore silently — could add logging here later
                    deepLinkHandler.consumeEvent()
                }
            }
        }
    }

    BaseScaffold(
        containerColor = BaseTheme.palette.neutral100,
        bottomBar = {
            if (!hideBottomBar) {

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
                        visibleTabs.forEach { tab ->
                            val isSelected =
                                currentBackStackEntry?.destination?.hierarchy?.any { it.hasRoute(tab.graphRoute) } == true

                            NavigationBarItem(
                                selected = isSelected,
                                onClick = {
                                    if (!isSelected) {
                                        val authenticatedRoutes = listOf(
                                            AppRoute.ProfileGraph,
                                            AppRoute.ReservationsGraph,
                                            AppRoute.CartGraph
                                        )
                                        if (tab.route in authenticatedRoutes &&
                                            state.role == AuthenticationRole.GUEST
                                        ) {
                                            authGuard.toggleShowSheet()
                                        } else {
                                            navController.navigate(tab.route) {
                                                popUpTo(navController.graph.findStartDestination().id) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    }
                                },
                                icon = {
                                    Icon(
                                        contentDescription = stringResource(tab.titleRes),
                                        painter = painterResource(tab.icon),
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
                                        text = stringResource(tab.titleRes),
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

        val accountInfo = AccountInfo(
            token = state.token,
            role = state.role,
        )

        val accountProvider = remember(accountInfo) {
            AccountProvider(accountInfo)
        }



        val providers: List<ComposableProvider> = remember(accountProvider) {
            listOf(accountProvider)
        }


        MultiProvider(
            providers = providers
        ) {
            Box(
                modifier = Modifier.fillMaxSize()
            ) {

                MainRoutes(
                    isChecking = state.isChecking,
                    role = state.role,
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
                        message = state.success!!.asString(),
                        onDismiss = { viewModel.onIntent(RootContract.Intent.ClearSuccess) }
                    )
                }


            }
        }


    }


}
