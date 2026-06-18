package com.example.greentasty.feature.dashboard.menu.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.menu.domain.model.DishDetailsModel
import com.example.greentasty.feature.dashboard.menu.domain.model.DishSortType
import com.example.greentasty.feature.dashboard.menu.domain.model.DishType
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.feature.dashboard.shared.domain.pagination.PagingState

sealed interface MenuContract {

    sealed interface Intent : UiIntent {

        data class FilerByType(val type: DishType): Intent

        data class SortBy(val sortType: DishSortType): Intent

        data class SelectDish(val id:String):Intent

        data object ClearDish: Intent

        data object FetchMenuDishes: Intent

        data object LoadNextPage: Intent
    }

    sealed interface Effect: UiEffect

    data class State(
        val dishes: PagingState<MenuDishModel> = PagingState(),
        val filterType: DishType = DishType.APPETIZER,
        val selectedDishId: String = "",
        val selectedDish: DishDetailsModel = DishDetailsModel.empty,
        val sortType: DishSortType = DishSortType.POPULARITY_DESCENDING,
        val error: String? = null
    ) : UiState

}