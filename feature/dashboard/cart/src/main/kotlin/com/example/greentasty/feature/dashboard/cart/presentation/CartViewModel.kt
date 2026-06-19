package com.example.greentasty.feature.dashboard.cart.presentation

import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.feature.dashboard.cart.domain.usecase.GetNotSubmittedOrdersUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.GetSubmittedOrdersUseCase
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class CartViewModel(
    private val getNotSubmittedOrdersUseCase: GetNotSubmittedOrdersUseCase,
    private val getSubmittedOrdersUseCase: GetSubmittedOrdersUseCase,
): BaseViewModel<CartContract.State, CartContract.Intent, CartContract.Effect>(
    CartContract.State()){


    override suspend fun handleIntent(intent: CartContract.Intent) {
         when(intent){
             CartContract.Intent.FetchNotSubmittedOrders -> {
                 getNotSubmittedOrders()
             }

             CartContract.Intent.FetchSubmittedOrders -> {
                 getSubmittedOrders()
             }
         }
    }


    private suspend fun getNotSubmittedOrders(){
        showLoading()
        getNotSubmittedOrdersUseCase(Unit).onSuccess {
            setState { copy(
                notSubmittedOrders = it
            ) }
        }
        hideLoading()
    }

    private suspend fun getSubmittedOrders(){
        showLoading()
        getSubmittedOrdersUseCase(Unit).onSuccess {
            setState { copy(
                submittedOrders = it
            ) }
        }
        hideLoading()
    }


}
