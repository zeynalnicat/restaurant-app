package com.example.greentasty.feature.dashboard.location.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.greentasty.uikit.components.providers.LocalNavigation
import org.koin.androidx.compose.koinViewModel


@Composable
fun LocationScreen(locationId: String) {

    val viewModel = koinViewModel<LocationViewModel>()
    val state by viewModel.uiState.collectAsState()
    val navHost = LocalNavigation.current.navController

    LaunchedEffect(Unit) {
        viewModel.onIntent(LocationContract.Intent.GetLocationDetail(locationId))
        viewModel.onIntent(LocationContract.Intent.GetSpecialtyDishes(locationId))
        viewModel.onIntent(LocationContract.Intent.GetReviews(locationId))
    }

    LocationContent(
        state = state,
        postIntent = viewModel::onIntent,
        navigateBack = { navHost.popBackStack() },
        navigateBookTable = { navHost.navigate(AppRoute.BookTable) }
    )

}