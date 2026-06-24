package com.example.greentasty.feature.dashboard.location.presentation

import android.util.Log
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.feature.dashboard.location.domain.model.ReviewUiType
import com.example.greentasty.feature.dashboard.location.domain.usecase.GetLocationDetailUseCase
import com.example.greentasty.feature.dashboard.location.domain.usecase.GetReviewsUseCase
import com.example.greentasty.feature.dashboard.location.domain.usecase.GetSpecialtyDishesUseCase
import com.example.greentasty.feature.dashboard.menu.domain.usecase.FetchDishDetailByIdUseCase
import com.example.greentasty.feature.dashboard.menu.domain.usecase.FetchMenuDishesUseCase
import com.example.greentasty.feature.dashboard.shared.domain.DishDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.pagination.PagingState
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class LocationViewModel(
    private val getLocationDetailUseCase: GetLocationDetailUseCase,
    private val getSpecialtyDishesUseCase: GetSpecialtyDishesUseCase,
    private val getReviewsUseCase: GetReviewsUseCase,
    private val fetchDishDetailByIdUseCase: FetchDishDetailByIdUseCase
) :
    BaseViewModel<LocationContract.State, LocationContract.Intent, LocationContract.Effect>(
        LocationContract.State()
    ) {
    override suspend fun handleIntent(intent: LocationContract.Intent) {
        when (intent) {
            is LocationContract.Intent.GetLocationDetail -> {
                getLocationDetail(intent.locationId)
            }

            is LocationContract.Intent.GetSpecialtyDishes -> {
                loadInitialDishes(intent.locationId)
            }

            LocationContract.Intent.LoadNextPage -> {
                loadNextDishes(currentState.location.id)
            }

            is LocationContract.Intent.GetReviews -> {
                loadInitialReviews(intent.locationId)
            }

            LocationContract.Intent.LoadNextPageReviews -> {
                loadNextReviews(currentState.location.id)
            }

            is LocationContract.Intent.FilterReviews -> {
                if (intent.type == currentState.reviewType) return
                setState { copy(reviewType = intent.type, reviews = PagingState()) }
                loadInitialReviews(currentState.location.id)
            }

            is LocationContract.Intent.SortReviews -> {
                if (intent.type == currentState.sortType) return
                setState { copy(sortType = intent.type, reviews = PagingState()) }
                loadInitialReviews(currentState.location.id)
            }

            LocationContract.Intent.ClearDish -> {
                setState {
                    copy(selectedDishId = "", selectedDish = DishDetailsModel.empty)
                }

            }

            is LocationContract.Intent.SelectDish -> {
                setState {
                    copy(selectedDishId = intent.id)
                }
                fetchDishDetailById()
            }
        }
    }

    private suspend fun getLocationDetail(locationId: String) {
        showLoading()
        getLocationDetailUseCase(GetLocationDetailUseCase.Params(locationId)).onSuccess {
            setState { copy(location = it) }
        }.onFailure {

        }
        hideLoading()
    }

    private suspend fun loadInitialDishes(locationId: String) {
        if (currentState.dishes.items.isNotEmpty()) return
        loadNextDishes(locationId)
    }

    private suspend fun loadNextDishes(locationId: String) {
        if (currentState.dishes.isLast || currentState.dishes.isLoading) return
        showLoading()
        setState { copy(dishes = dishes.copy(isLoading = true)) }

        getSpecialtyDishesUseCase(
            GetSpecialtyDishesUseCase.Params(
                locationId,
                currentState.dishes.page
            )
        ).onSuccess { page ->
            setState {
                copy(
                    dishes = dishes.copy(
                        items = dishes.items + page.items,
                        page = dishes.page + 1,
                        isLast = page.isLast,
                        isLoading = false
                    )
                )
            }

            Log.e("dishes", "loadNextPage: ${currentState.dishes.items}")
        }.onFailure {
            setState { copy(dishes = dishes.copy(isLoading = false)) }
        }
        hideLoading()
    }

    private suspend fun loadInitialReviews(locationId: String) {
        if (currentState.reviews.items.isNotEmpty()) return
        loadNextReviews(locationId)
    }

    private suspend fun loadNextReviews(locationId: String) {
        if (currentState.reviews.isLast || currentState.reviews.isLoading) return

        showLoading()
        setState {
            copy(reviews = reviews.copy(isLoading = true))

        }

        getReviewsUseCase(
            GetReviewsUseCase.Params(
                locationId,
                currentState.reviewType,
                currentState.reviews.page,
                currentState.sortType
            )
        ).onSuccess { page ->
            setState {
                copy(
                    reviews = reviews.copy(
                        items = reviews.items + page.items,
                        page = reviews.page + 1,
                        isLast = page.isLast,
                        isLoading = false,
                        hasLoaded = true
                    )
                )
            }
        }.onFailure {
            setState { copy(reviews = reviews.copy(isLoading = false, hasLoaded = true)) }

        }

        hideLoading()
    }

    private suspend fun fetchDishDetailById() {
        showLoading()

        fetchDishDetailByIdUseCase(FetchDishDetailByIdUseCase.Params(currentState.selectedDishId)).onSuccess {
            setState {
                copy(
                    selectedDish = it
                )
            }

        }

        hideLoading()


    }


}