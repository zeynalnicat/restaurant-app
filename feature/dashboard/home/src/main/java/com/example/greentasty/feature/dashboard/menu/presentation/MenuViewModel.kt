package com.example.greentasty.feature.dashboard.menu.presentation

import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.feature.dashboard.menu.domain.usecase.FetchMenuDishesUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class MenuViewModel(
    private val fetchMenuDishesUseCase: FetchMenuDishesUseCase
) : BaseViewModel<MenuContract.State, MenuContract.Intent, MenuContract.Effect>(
    MenuContract.State()
) {
    override suspend fun handleIntent(intent: MenuContract.Intent) {
        when (intent) {
            is MenuContract.Intent.FetchMenuDishes -> {
                loadInitial()
            }

            MenuContract.Intent.LoadNextPage -> {
                loadNextPage()
            }
        }
    }

    private fun loadInitial() {
        if (currentState.dishes.isNotEmpty()) return
        loadNextPage()
    }


    private fun loadNextPage() {
        if (currentState.isLast || currentState.isLoadingMore) return
        setState { copy(isLoadingMore = true) }

        viewModelScope.launch {
            showLoading()
            fetchMenuDishesUseCase(FetchMenuDishesUseCase.Params(currentState.page)).onSuccess { page ->
                setState {
                    copy(
                        page = page.page + 1,
                        isLast = page.isLast,
                        dishes = dishes + page.items,
                        isLoadingMore = false
                    )
                }
            }.onFailure {
                setState { copy(isLoadingMore = false) }

            }
            hideLoading()


        }
    }


}