package com.example.greentasty.feature.dashboard.cart.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel

sealed interface CartContract {

    sealed interface Intent : UiIntent {
        data object FetchOrders : Intent

        data class IncrementQuantity(val reservationId:String,val dishId:String) : Intent

        data class DecrementQuantity(val reservationId:String,val dishId:String) : Intent

        data class DeleteDish(val reservationId:String,val dishId:String) : Intent

        data class SubmitOrder(val reservationId:String) : Intent

        data class CancelOrder(val reservationId: String): Intent



    }


    sealed interface Effect : UiEffect
    data class State(
        val cart: CartModel = CartModel.EMPTY,

        ) : UiState

}