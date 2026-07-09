package com.example.greentasty.feature.dashboard.cart.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderModel

sealed interface CartContract {

    sealed interface Intent : UiIntent {
        data class FetchOrders(val reservationId:String) : Intent

        data class EditPreOrder(val reservationId:String): Intent

        data object ClearEditPreOrder: Intent

        data class IncrementQuantity(val reservationId:String,val dishId:String) : Intent

        data class DecrementQuantity(val reservationId:String,val dishId:String,) : Intent

        data class ModifyQuantity(val reservationId:String,val dishId:String,val delta:Int) : Intent

        data class AddDish(val reservationId:String,val locationId:String) : Intent

        data class DeleteDish(val reservationId:String,val dishId:String) : Intent


        data class SubmitOrder(val reservationId:String) : Intent

        data class CancelOrder(val reservationId: String): Intent

        data object Refresh: Intent



    }


    sealed interface Effect : UiEffect {
        data class NavigateMenu(val locationId:String,val reservationId:String) : Effect
    }

    data class State(
        val cart: CartModel = CartModel.EMPTY,
        val isLoading: Boolean = false,
        val selectedPreOrder: OrderModel? = null,
        val filterByReservationId: String = ""

        ) : UiState

}