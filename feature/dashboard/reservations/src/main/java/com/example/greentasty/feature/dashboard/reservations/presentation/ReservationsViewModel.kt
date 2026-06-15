package com.example.greentasty.feature.dashboard.reservations.presentation

import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.feature.dashboard.reservations.domain.usecase.GetReservationsUseCase
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class ReservationsViewModel(
    private val getReservationsUseCase: GetReservationsUseCase
):
    BaseViewModel<ReservationsContract.State, ReservationsContract.Intent, ReservationsContract.Effect>(
    ReservationsContract.State()) {


    override suspend fun handleIntent(intent: ReservationsContract.Intent) {
        when(intent){
            ReservationsContract.Intent.GetReservations -> getReservations()
        }
    }


    private suspend fun getReservations(){
         showLoading()
         getReservationsUseCase(Unit).onSuccess {
             setState {
                 copy(
                      reservations = it
                 )
             }
         }.onFailure {
             it.printStackTrace()
         }
        hideLoading()
    }

}