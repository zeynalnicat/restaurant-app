package com.example.greentasty.feature.dashboard.home.presentation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun HomeContent(
    state: HomeContract.State,
    postIntent: (HomeContract.Intent) -> Unit
) {
    Text(text = "Home Screen")
}
