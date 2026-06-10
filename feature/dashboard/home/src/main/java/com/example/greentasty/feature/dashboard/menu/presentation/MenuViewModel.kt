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

    private suspend fun loadInitial() {
        if (currentState.dishes.items.isNotEmpty()) return
        loadNextPage()
    }


    private suspend fun loadNextPage() {
        if (currentState.dishes.isLast || currentState.dishes.isLoading) return
        setState { copy(dishes = dishes.copy(isLoading = true)) }


        showLoading()
        fetchMenuDishesUseCase(FetchMenuDishesUseCase.Params(currentState.dishes.page)).onSuccess { page ->
            setState {

                copy(
                    dishes = dishes.copy(
                        items = dishes.items + page.items,
                        page = page.page + 1,
                        isLast = page.isLast,
                        isLoading = false
                    )
                )


            }
        }.onFailure {
            setState { copy(dishes = dishes.copy(isLoading = false)) }

        }
        hideLoading()


    }


}