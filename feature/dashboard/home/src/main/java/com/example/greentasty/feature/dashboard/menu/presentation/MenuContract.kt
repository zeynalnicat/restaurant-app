package com.example.greentasty.feature.dashboard.menu.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.shared.domain.DishDetailsModel
import com.example.greentasty.feature.dashboard.menu.domain.model.DishSortType
import com.example.greentasty.feature.dashboard.menu.domain.model.DishType
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.feature.dashboard.shared.domain.pagination.PagingState

sealed interface MenuContract {

    sealed interface Intent : UiIntent {

        data class FilerByType(val type: DishType) : Intent

        data class SortBy(val sortType: DishSortType) : Intent

        data class SelectDish(val id: String) : Intent

        data object ClearDish : Intent

        data object ResetMenu : Intent

        data class PreOrder(val dishId: String) : Intent

        data class SetReservationId(val reservationId: String): Intent

        data class FetchMenuDishes(
            val isVisitor: Boolean,
            val locationId: String,
        ) : Intent

        data object FetchDishDetails : Intent

        data object LoadNextPage : Intent
    }

    sealed interface Effect : UiEffect

    data class State(
        val dishes: PagingState<MenuDishModel> = PagingState(),
        val filterType: DishType = DishType.APPETIZER,
        val isVisitor: Boolean = false,
        val selectedDishId: String = "",
        val locationId: String = "",
        val reservationId: String = "",
        val selectedDish: DishDetailsModel = DishDetailsModel.empty,
        val sortType: DishSortType = DishSortType.POPULARITY_DESCENDING,
        val error: String? = null
    ) : UiState

}