package com.example.greentasty.feature.dashboard.cart.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel

sealed interface CartContract {

    sealed interface Intent: UiIntent{
        data object FetchNotSubmittedOrders: Intent

        data object FetchSubmittedOrders:Intent
    }


    sealed interface Effect: UiEffect
    data class State(
        val isLoading: Boolean = false,
        val submittedOrders:List<CartModel> = emptyList(),
        val notSubmittedOrders: List<CartModel> = emptyList(),

        ): UiState

}