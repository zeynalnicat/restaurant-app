package com.example.greentasty.feature.dashboard.cart.presentation

import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.feature.dashboard.cart.domain.usecase.CancelOrderUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.ChangeItemQuantityUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.DeleteDishUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.GetOrdersUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.SubmitOrderUseCase
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class CartViewModel(
    private val getOrdersUseCase: GetOrdersUseCase,
    private val changeItemQuantityUseCase: ChangeItemQuantityUseCase,
    private val deleteDishUseCase: DeleteDishUseCase,
    private val submitOrderUseCase: SubmitOrderUseCase,
    private val cancelOrderUseCase: CancelOrderUseCase,
) : BaseViewModel<CartContract.State, CartContract.Intent, CartContract.Effect>(
    CartContract.State()
) {


    override suspend fun handleIntent(intent: CartContract.Intent) {
        when (intent) {
            is CartContract.Intent.FetchOrders -> fetchOrders()
            is CartContract.Intent.IncrementQuantity -> {
                incrementQuantity(intent.reservationId, intent.dishId)
            }

            is CartContract.Intent.DecrementQuantity -> {
                decrementQuantity(intent.reservationId, intent.dishId)
            }

            is CartContract.Intent.DeleteDish -> {
                deleteDish(intent.reservationId, intent.dishId)
            }

            is CartContract.Intent.SubmitOrder -> {
                submitOrder(intent.reservationId)
            }

            is CartContract.Intent.CancelOrder -> {
                cancelOrder(intent.reservationId)
            }
        }
    }

    private suspend fun deleteDish(reservationId: String, dishId: String) {

        deleteDishUseCase(DeleteDishUseCase.Params(reservationId, dishId)).onSuccess {

            val order = currentState.cart.draftOrders
                .find { it.reservationId == reservationId }

            val dishToRemove = order?.items
                ?.find { it.id == dishId }

            if (order != null && dishToRemove != null) {

                val newItems = order.items.filter { it.id != dishId }

                val newTotalPrice = order.totalPrice -
                        (dishToRemove.price * dishToRemove.quantity)

                val newOrder = order.copy(
                    items = newItems,
                    totalPrice = newTotalPrice
                )

                val newOrders = currentState.cart.draftOrders.map {
                    if (it.reservationId == reservationId) newOrder else it
                }

                setState {
                    copy(cart = currentState.cart.copy(draftOrders = newOrders))
                }
            }

        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }
    }

    private suspend fun decrementQuantity(reservationId: String, dishId: String) {

        val order = currentState.cart.draftOrders
            .find { it.reservationId == reservationId } ?: return

        val dish = order.items
            .find { it.id == dishId } ?: return

        val newQuantity = dish.quantity - 1

        if (newQuantity <= 0) {
            deleteDish(reservationId, dishId)
            return
        }

        changeItemQuantityUseCase(
            ChangeItemQuantityUseCase.Params(
                reservationId,
                dishId,
                newQuantity
            )
        ).onSuccess { newDish ->

            val newItems = order.items.map {
                if (it.id == dishId) newDish else it
            }

            val newOrder = order.copy(
                items = newItems,
                totalPrice = newItems.sumOf { it.price * it.quantity }
            )

            val newOrders = currentState.cart.draftOrders.map {
                if (it.reservationId == reservationId) newOrder else it
            }

            setState {
                copy(cart = currentState.cart.copy(draftOrders = newOrders))
            }

        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }
    }

    private suspend fun incrementQuantity(reservationId: String, dishId: String) {
        val order = currentState.cart.draftOrders
            .find { it.reservationId == reservationId } ?: return

        val dish = order.items
            .find { it.id == dishId } ?: return

        val newQuantity = dish.quantity + 1

        changeItemQuantityUseCase(
            ChangeItemQuantityUseCase.Params(
                reservationId,
                dishId,
                quantity = newQuantity
            )
        ).onSuccess { newDish ->

            val newItems = order.items.map {
                if (it.id == dishId) newDish else it
            }

            val newOrder = order.copy(
                items = newItems,
                totalPrice = newItems.sumOf { it.price * it.quantity }
            )

            val newOrders = currentState.cart.draftOrders.map {
                if (it.reservationId == reservationId) newOrder else it
            }

            setState {
                copy(cart = currentState.cart.copy(draftOrders = newOrders))
            }

        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }
    }

    private suspend fun fetchOrders() {
        showLoading()

        getOrdersUseCase(Unit).onSuccess {
            setState { copy(cart = it) }
        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }

        hideLoading()
    }

    private suspend fun submitOrder(reservationId: String) {
        showLoading()
        submitOrderUseCase(SubmitOrderUseCase.Params(reservationId)).onSuccess {
            setState {
                copy(
                    cart = currentState.cart.copy(
                        submittedOrders = currentState.cart.submittedOrders + it,
                        draftOrders = currentState.cart.draftOrders.filter { order -> order.reservationId != reservationId })
                )
            }
        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    private suspend fun cancelOrder(reservationId: String) {
        showLoading()
        cancelOrderUseCase(CancelOrderUseCase.Params(reservationId)).onSuccess {
            setState {
                copy(
                    cart = currentState.cart.copy(
                        submittedOrders = currentState.cart.draftOrders.filter { order -> order.reservationId != reservationId })
                )
            }
        }.onFailure {
            showError(it.message ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }


}
