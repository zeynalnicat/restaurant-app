package com.example.greentasty.feature.dashboard.menu.presentation

import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.feature.dashboard.menu.domain.model.DishDetailsModel
import com.example.greentasty.feature.dashboard.menu.domain.usecase.FetchDishDetailByIdUseCase
import com.example.greentasty.feature.dashboard.menu.domain.usecase.FetchMenuDishesUseCase
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class MenuViewModel(
    private val fetchMenuDishesUseCase: FetchMenuDishesUseCase,
    private val fetchDishDetailByIdUseCase: FetchDishDetailByIdUseCase,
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

            is MenuContract.Intent.FilerByType -> {
                setState { copy(filterType = intent.type) }
            }

            is MenuContract.Intent.SortBy -> {
                setState { copy(sortType = intent.sortType) }
            }

            is MenuContract.Intent.SelectDish -> {
                setState {
                    copy(selectedDishId = intent.id)
                }
                fetchDishDetailById()
            }

            MenuContract.Intent.ClearDish -> {
                setState {
                    copy(selectedDishId = "", selectedDish = DishDetailsModel.empty)
                }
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