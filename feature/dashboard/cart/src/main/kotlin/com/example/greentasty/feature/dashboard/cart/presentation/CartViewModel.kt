package com.example.greentasty.feature.dashboard.cart.presentation

import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.feature.dashboard.cart.domain.usecase.GetNotSubmittedOrdersUseCase
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class CartViewModel(
    private val getNotSubmittedOrdersUseCase: GetNotSubmittedOrdersUseCase
): BaseViewModel<CartContract.State, CartContract.Intent, CartContract.Effect>(
    CartContract.State()){


    override suspend fun handleIntent(intent: CartContract.Intent) {
         when(intent){
             CartContract.Intent.FetchNotSubmittedOrders -> {
                 getNotSubmittedOrders()
             }
         }
    }


    private suspend fun getNotSubmittedOrders(){
        getNotSubmittedOrdersUseCase(Unit).onSuccess {
            setState { copy(
                notSubmittedOrders = it
            ) }
        }
    }


}
