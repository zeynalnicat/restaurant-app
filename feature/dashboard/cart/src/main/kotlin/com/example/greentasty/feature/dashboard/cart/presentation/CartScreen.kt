package com.example.greentasty.feature.dashboard.cart.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.uikit.components.providers.LocalNavigation
import org.koin.androidx.compose.koinViewModel


@Composable
fun CartScreen(
    reservationId: String = "",
) {

    val viewModel = koinViewModel<CartViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navHost = LocalNavigation.current.navController

    LaunchedEffect(Unit) {
        viewModel.onIntent(CartContract.Intent.FetchOrders(reservationId))
    }


    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is CartContract.Effect.NavigateMenu -> {
                    navHost.navigate(
                        AppRoute.HomeGraph.Menu(
                            reservationId = effect.reservationId,
                            locationId = effect.locationId
                        )
                    )
                }

            }
        }
    }

    CartContent(
        state = state,
        postIntent = viewModel::onIntent,
        navigateReservations = { navHost.navigate(AppRoute.ReservationsGraph.Reservations) },
        navigateBack = { navHost.popBackStack() }
    )

}