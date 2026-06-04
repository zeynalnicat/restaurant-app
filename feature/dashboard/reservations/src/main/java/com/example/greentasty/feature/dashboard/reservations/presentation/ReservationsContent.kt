package com.example.greentasty.feature.dashboard.reservations.presentation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun ReservationsContent(
    state: ReservationsContract.State,
    postIntent: (ReservationsContract.Intent) -> Unit
) {
    Text(text = "Reservations Screen")
}
