package com.example.greentasty.feature.dashboard.reservations.presentation

import AppRoute
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.feature.dashboard.shared.presentation.FeedbackContract
import com.example.greentasty.feature.dashboard.shared.presentation.FeedbackViewModel
import com.example.greentasty.uikit.components.providers.LocalNavigation
import org.koin.androidx.compose.koinViewModel


@Composable
fun ReservationsScreen() {
    val viewModel = koinViewModel<ReservationsViewModel>()
    val feedbackViewModel = koinViewModel<FeedbackViewModel>()

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val feedbackState by feedbackViewModel.uiState.collectAsStateWithLifecycle()

    val navHostController = LocalNavigation.current.navController

    ReservationsContent(
        state = state,
        postIntent = { intent ->
            when (intent) {
                is ReservationsContract.Intent.ReservationSelected ->
                    feedbackViewModel.onIntent(FeedbackContract.Intent.ReservationSelected(intent.reservationId))

                is ReservationsContract.Intent.GetReservationFeedback ->
                    feedbackViewModel.onIntent(FeedbackContract.Intent.GetReservationFeedback(intent.reservationId))

                else -> viewModel.onIntent(intent)
            }
        },
        feedbackState = feedbackState,
        postFeedbackIntent = feedbackViewModel::onIntent,
        navigateBookTable = {
            navHostController.navigate(AppRoute.BookTable) {
                popUpTo(navHostController.graph.id)
            }
        },
        navigateMenu = { locationId, reservationId ->
            navHostController.navigate(AppRoute.Menu(locationId, reservationId))
        },
        navigateCart = { reservationId ->
            navHostController.navigate(AppRoute.ReservationsGraph.Cart(reservationId))
        }
    )
}