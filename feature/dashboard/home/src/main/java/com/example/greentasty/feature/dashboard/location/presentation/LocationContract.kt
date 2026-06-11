package com.example.greentasty.feature.dashboard.location.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.feature.dashboard.location.domain.model.LocationDetailModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import com.example.greentasty.feature.dashboard.shared.domain.ReviewModel
import com.example.greentasty.feature.dashboard.shared.domain.pagination.PagingState

sealed interface LocationContract {

    sealed interface Intent : UiIntent {
        data class GetLocationDetail(val locationId: String) : Intent

        data class GetSpecialtyDishes(val locationId: String) : Intent

        data class GetReviews(val locationId: String) : Intent

        data object LoadNextPageReviews : Intent

        data object LoadNextPage : Intent
    }

    sealed interface Effect : UiEffect

    data class State(
        val location: LocationDetailModel = LocationDetailModel.empty,
        val dishes: PagingState<MenuDishModel> = PagingState(),
        val reviews: PagingState<ReviewModel> = PagingState(),
        val isLoading: Boolean = false,
    ) : UiState
}