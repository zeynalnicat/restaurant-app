package com.example.greentasty.feature.dashboard.profile.presentation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun ProfileContent(
    state: ProfileContract.State,
    postIntent: (ProfileContract.Intent) -> Unit
) {
    Text(text = "Profile Screen")
}
