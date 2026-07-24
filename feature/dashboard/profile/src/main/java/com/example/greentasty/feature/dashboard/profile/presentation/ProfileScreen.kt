package com.example.greentasty.feature.dashboard.profile.presentation

import AppRoute
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.feature.auth.login.presentation.manager.GoogleAuthManager
import com.example.greentasty.uikit.components.providers.LocalNavigation
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject


@Composable
fun ProfileScreen() {

    val viewModel = koinViewModel<ProfileViewModel>()
    val googleAuthManager: GoogleAuthManager = koinInject()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navHost = LocalNavigation.current.navController

    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ProfileContract.Effect.NavigateToLogin -> {
                    googleAuthManager.signOut {
                        navHost.navigate(AppRoute.Login) {
                            popUpTo(0) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                }


            }
        }
    }

    ProfileContent(
        state = state,
        postIntent = viewModel::onIntent
    )

}