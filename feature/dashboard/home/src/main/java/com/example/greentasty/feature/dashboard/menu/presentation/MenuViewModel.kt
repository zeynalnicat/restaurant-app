package com.example.greentasty.feature.dashboard.menu.presentation

import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.feature.dashboard.menu.domain.usecase.FetchDishDetailByIdUseCase
import com.example.greentasty.feature.dashboard.menu.domain.usecase.FetchMenuDishesForVisitorUseCase
import com.example.greentasty.feature.dashboard.menu.domain.usecase.FetchMenuDishesUseCase
import com.example.greentasty.feature.dashboard.menu.domain.usecase.PreOrderDishUseCase
import com.example.greentasty.feature.dashboard.shared.domain.DishDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.pagination.PagingState
import com.example.greentasty.feature.dashboard.shared.interactor.DishInteractor
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class MenuViewModel(
    private val fetchMenuDishesUseCase: FetchMenuDishesUseCase,
    private val fetchDishDetailByIdUseCase: FetchDishDetailByIdUseCase,
    private val fetchMenuDishesForVisitorUseCase: FetchMenuDishesForVisitorUseCase,
    private val preOrderDishUseCase: PreOrderDishUseCase,
    private val dishInteractor: DishInteractor,
) : BaseViewModel<MenuContract.State, MenuContract.Intent, MenuContract.Effect>(
    MenuContract.State()
) {

    init {
        viewModelScope.launch {
            dishInteractor.menu.collect { dish->
                val searchedDishes = currentState.dishes.items.map {
                    it.copy(quantity = dish.find { d->d.dishId == it.id }?.count ?: 0)
                }

                setState {
                    copy(
                        dishes = dishes.copy(
                            items = searchedDishes
                        )
                    )
                }

            }
        }
    }


    override suspend fun handleIntent(intent: MenuContract.Intent) {
        when (intent) {
            is MenuContract.Intent.FetchMenuDishes -> {
                loadInitial(intent.isVisitor, intent.locationId)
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

            MenuContract.Intent.FetchDishDetails -> {
                fetchDishDetailById()
            }

            MenuContract.Intent.ResetMenu -> {
                setState {
                    copy(dishes = PagingState())
                }
                loadInitial(isVisitor = false, currentState.locationId)
            }

            is MenuContract.Intent.PreOrder -> {
                preOrderDish(intent.dishId)
            }

            is MenuContract.Intent.SetReservationId -> {
                setState { copy(reservationId = intent.reservationId) }
            }
        }
    }

    private suspend fun loadInitial(isVisitor: Boolean, locationId: String) {
        setState { copy(isVisitor = isVisitor, locationId = locationId) }

        if (currentState.dishes.items.isNotEmpty()) return
        loadNextPage()
    }


    private suspend fun loadNextPage() {
        if (currentState.dishes.isLast || currentState.dishes.isLoading) return
        setState { copy(dishes = dishes.copy(isLoading = true)) }


        showLoading()

        if (!currentState.isVisitor) {
            fetchMenuDishesUseCase(
                FetchMenuDishesUseCase.Params(
                    dishType = currentState.filterType,
                    sortType = currentState.sortType,
                    locationId = currentState.locationId,
                    page = currentState.dishes.page,
                )
            ).onSuccess { page ->
                val currentMenu = dishInteractor.menu.value
                setState {
                    copy(
                        dishes = dishes.copy(
                            items = (dishes.items + page.items).distinctBy { it.id }.map { d ->
                                d.copy(quantity = currentMenu.find { it.dishId == d.id }?.count ?: d.quantity)
                            },
                            page = page.page + 1,
                            isLast = page.isLast,
                            isLoading = false
                        )
                    )
                }

            }.onFailure {
                setState { copy(dishes = dishes.copy(isLoading = false)) }

            }
        } else {
            fetchMenuDishesForVisitorUseCase(FetchMenuDishesForVisitorUseCase.Params(currentState.dishes.page)).onSuccess { page ->
                setState {

                    copy(
                        dishes = dishes.copy(
                            items = (dishes.items + page.items).distinctBy { it.id },
                            page = page.page + 1,
                            isLast = page.isLast,
                            isLoading = false
                        )
                    )


                }
            }.onFailure {
                setState { copy(dishes = dishes.copy(isLoading = false)) }

            }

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

    private suspend fun preOrderDish(dishId:String) {
        showLoading()
        preOrderDishUseCase(
            PreOrderDishUseCase.Params(
                currentState.reservationId,
                dishId,
                1
            )
        ).onSuccess {
            showSuccess(UiText.StringResource(Strings.menu_preorder_success))

            if (dishInteractor.existInMenu(dishId)) {
                val current = dishInteractor.menu.value.find { it.dishId == dishId }?.count ?: 0
                dishInteractor.updateMenu(dishId, current + 1)
            } else {
                dishInteractor.addMenu(dishId, 1)
            }

            setState {
                copy(
                    selectedDish = DishDetailsModel.empty,
                    selectedDishId = ""
                )
            }
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    override fun onCleared() {
        super.onCleared()
        dishInteractor.reset()
    }


}