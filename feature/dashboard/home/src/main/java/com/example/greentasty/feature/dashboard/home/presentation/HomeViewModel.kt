package com.example.greentasty.feature.dashboard.home.presentation

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.feature.dashboard.home.domain.usecase.FetchPopularDishUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class HomeViewModel(
    private val fetchPopularDishUseCase: FetchPopularDishUseCase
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
        }
    }

    private fun  loadInitial() {
        if (currentState.popularDishes.isNotEmpty()) return
        loadNextPage()
    }



    private fun loadNextPage() {

        if (currentState.isLast || currentState.isLoadingMore) return

        setState { copy(isLoadingMore = true) }
        viewModelScope.launch {
            fetchPopularDishUseCase(
                params = FetchPopularDishUseCase.Params(
                    page = currentState.page,
                )
            ).onSuccess { page ->
                Log.i("dishes",page.toString())
                 setState {
                     copy(
                         popularDishes = popularDishes + page.items,
                         page = page.page + 1,
                         isLast = page.isLast,
                         isLoadingMore = false
                     )
                 }
            }.onFailure {
                setState { copy(isLoadingMore = false) }
                Log.i("dishes",it.toString())
            }
        }
    }


}