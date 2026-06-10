package com.example.greentasty.feature.dashboard.home.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import org.koin.androidx.compose.koinViewModel
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.greentasty.uikit.components.providers.LocalNavigation


@Composable
fun HomeScreen() {

    val viewModel = koinViewModel<HomeViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navigation: NavHostController = LocalNavigation.current.navController


    HomeContent(
        state = state,
        postIntent = viewModel::onIntent,
        navigateMenu = { navigation.navigate(AppRoute.HomeGraph.Menu) },
        navigateDetail = { navigation.navigate(AppRoute.HomeGraph.Location(it)) }
    )

}