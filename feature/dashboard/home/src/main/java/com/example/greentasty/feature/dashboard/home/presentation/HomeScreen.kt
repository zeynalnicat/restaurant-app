package com.example.greentasty.feature.dashboard.home.presentation

import AppRoute
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.greentasty.feature.dashboard.shared.presentation.FeedbackContract
import com.example.greentasty.feature.dashboard.shared.presentation.FeedbackViewModel
import com.example.greentasty.feature.dashboard.shared.presentation.components.GiveFeedbackBottomSheet
import com.example.greentasty.uikit.components.providers.LocalNavigation
import org.koin.androidx.compose.koinViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    anonymousFeedbackReservationId: String? = null,
    anonymousFeedbackToken: String? = null,
) {
    val viewModel = koinViewModel<HomeViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val feedbackViewModel = koinViewModel<FeedbackViewModel>()
    val feedbackState by feedbackViewModel.uiState.collectAsStateWithLifecycle()

    val navigation: NavHostController = LocalNavigation.current.navController
    val feedbackSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(anonymousFeedbackToken, anonymousFeedbackReservationId) {
        if (!anonymousFeedbackToken.isNullOrBlank() &&
            !anonymousFeedbackReservationId.isNullOrBlank()
        ) {
            feedbackViewModel.onIntent(
                FeedbackContract.Intent.AnonymousFeedbackReceived(
                    reservationId = anonymousFeedbackReservationId,
                    token = anonymousFeedbackToken,
                )
            )
        }
    }

    HomeContent(
        state = state,
        postIntent = viewModel::onIntent,
        navigateMenu = { navigation.navigate(AppRoute.Menu()) },
        navigateDetail = { navigation.navigate(AppRoute.Location(it)) }
    )


    AnimatedVisibility(visible = feedbackState.reservationId.isNotEmpty()) {
        GiveFeedbackBottomSheet(
            state = feedbackState,
            postIntent = feedbackViewModel::onIntent,
            sheetState = feedbackSheetState,
        )
    }
}