package com.example.greentasty.feature.dashboard.cart.presentation

import com.example.greentasty.core.common.BaseViewModel
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class CartViewModel: BaseViewModel<CartContract.State, CartContract.Intent, CartContract.Effect>(
    CartContract.State()){


    override suspend fun handleIntent(intent: CartContract.Intent) {

    }


}
