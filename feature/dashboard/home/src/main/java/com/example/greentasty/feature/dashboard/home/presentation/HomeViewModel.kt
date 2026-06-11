package com.example.greentasty.feature.dashboard.home.presentation

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.feature.dashboard.home.domain.usecase.FetchLocationsUseCase
import com.example.greentasty.feature.dashboard.home.domain.usecase.FetchPopularDishUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class HomeViewModel(
    private val fetchPopularDishUseCase: FetchPopularDishUseCase,
    private val fetchLocationsUseCase: FetchLocationsUseCase,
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
        }
    }

    private suspend fun fetchLocations() {
        showLoading()
        fetchLocationsUseCase(Unit).onSuccess {
            Log.i("locations", it.toString())
            setState { copy(locations = it) }
        }.onFailure {
            Log.i("locations", it.toString())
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


}
