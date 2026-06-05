package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.BaseViewModel
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class ReservationsViewModel:
    BaseViewModel<ReservationsContract.State, ReservationsContract.Intent, ReservationsContract.Effect>(
    ReservationsContract.State()) {


    override suspend fun handleIntent(intent: ReservationsContract.Intent) {
        TODO("Not yet implemented")
    }


}