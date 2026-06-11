package com.example.greentasty.feature.dashboard.menu.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.feature.dashboard.shared.domain.pagination.PagingState

sealed interface MenuContract {

    sealed interface Intent : UiIntent {
        data object FetchMenuDishes: Intent

        data object LoadNextPage: Intent
    }

    sealed interface Effect: UiEffect

    data class State(
        val dishes: PagingState<MenuDishModel> = PagingState(),
        val error: String? = null
    ) : UiState

}