package com.example.greentasty.feature.dashboard.home.presentation

import android.util.Log
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.feature.dashboard.home.domain.usecase.FetchLocationsUseCase
import com.example.greentasty.feature.dashboard.home.domain.usecase.FetchPopularDishUseCase
import com.example.greentasty.feature.dashboard.menu.domain.usecase.FetchDishDetailByIdUseCase
import com.example.greentasty.feature.dashboard.shared.domain.DishDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.pagination.PagingState
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class HomeViewModel(
    private val fetchPopularDishUseCase: FetchPopularDishUseCase,
    private val fetchLocationsUseCase: FetchLocationsUseCase,
    private val fetchDishDetailByIdUseCase: FetchDishDetailByIdUseCase,
) : BaseViewModel<HomeContract.State, HomeContract.Intent, HomeContract.Effect>(
    HomeContract.State()
) {


    override suspend fun handleIntent(intent: HomeContract.Intent) {
        when (intent) {
            is HomeContract.Intent.LoadNextPage -> {
                loadNextPage()
            }

            is HomeContract.Intent.FetchPopularDishes -> {
                loadInitial()
            }

            HomeContract.Intent.FetchLocations -> {
                fetchLocations()
            }

            is HomeContract.Intent.SelectDish -> {
                setState {
                    copy(selectedDishId = intent.id)

                }
                fetchDishDetailById()
            }

            HomeContract.Intent.ClearDish -> {
                setState {
                    copy(selectedDishId = "", selectedDish = DishDetailsModel.empty)

                }
            }

            HomeContract.Intent.Refresh -> {
                setState {
                    copy(
                        popularDishes = PagingState(),
                        locations = emptyList(),
                        selectedDishId = "",
                        selectedDish = DishDetailsModel.empty
                    )
                }
                loadInitial()
                fetchLocations()

            }
        }
    }

    private suspend fun fetchLocations() {
        if (currentState.locations.isNotEmpty()) return
        showLoading()
        setState { copy(isLocationLoading = true) }
        fetchLocationsUseCase(Unit).onSuccess {
            Log.i("locations", it.toString())
            setState { copy(locations = it, isLocationLoading = false) }
        }.onFailure {
            Log.i("locations", it.toString())
            setState { copy(isLocationLoading = false) }
        }
        hideLoading()
    }

    private suspend fun loadInitial() {
        if (currentState.popularDishes.items.isNotEmpty()) return
        loadNextPage()
    }


    private suspend fun loadNextPage() {

        if (currentState.popularDishes.isLast || currentState.popularDishes.isLoading) return

        setState { copy(popularDishes = popularDishes.copy(isLoading = true)) }
        showLoading()
        fetchPopularDishUseCase(
            params = FetchPopularDishUseCase.Params(
                page = currentState.popularDishes.page,
            )
        ).onSuccess { page ->
            setState {
                copy(
                    popularDishes = popularDishes.copy(
                        items = popularDishes.items + page.items,
                        page = page.page + 1,
                        isLast = page.isLast,
                        isLoading = false
                    )
                )

            }
        }.onFailure {
            setState {copy(popularDishes = popularDishes.copy(isLoading = false)) }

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
