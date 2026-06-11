package com.example.greentasty.feature.dashboard.home.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.shared.domain.LocationModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.feature.dashboard.shared.domain.pagination.PagingState

sealed interface HomeContract {


    sealed interface Intent: UiIntent {

        data object FetchLocations: Intent
        data object FetchPopularDishes : Intent

        data object LoadNextPage: Intent
    }


    sealed interface Effect: UiEffect

    data class State(
        val popularDishes: PagingState<MenuDishModel> = PagingState(),
        val locations: List<LocationModel> = emptyList(),
        val error: String? = null
    ) : UiState
}