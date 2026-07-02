package com.example.greentasty.feature.dashboard.profile.presentation

import AppRoute
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.core.common.util.findActivity
import com.example.greentasty.uikit.components.providers.LocalNavigation
import org.koin.androidx.compose.koinViewModel


@Composable
fun ProfileScreen() {

    val viewModel = koinViewModel<ProfileViewModel>()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navHost = LocalNavigation.current.navController
    val context = LocalContext.current

    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ProfileContract.Effect.NavigateToLogin -> {
                    navHost.navigate(AppRoute.Login) {
                        popUpTo(0) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }

                ProfileContract.Effect.ReloadActivity -> {
                    context.findActivity()?.recreate()
                }

            }
        }
    }

    ProfileContent(
        state = state,
        postIntent = viewModel::onIntent
    )

}