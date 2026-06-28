package com.example.greentasty.feature.dashboard.menu.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import com.example.greentasty.uikit.components.providers.LocalNavigation


@Composable
fun MenuScreen(locationId:String,reservationId:String) {

    val viewModel = koinViewModel<MenuViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navigation: NavHostController = LocalNavigation.current.navController

    LaunchedEffect(Unit) {
        viewModel.onIntent(MenuContract.Intent.SetReservationId(reservationId))
    }

    MenuContent(
        state = state,
        postIntent = viewModel::onIntent,
        navigateBack = { navigation.popBackStack() },
        locationId = locationId,
    )

}