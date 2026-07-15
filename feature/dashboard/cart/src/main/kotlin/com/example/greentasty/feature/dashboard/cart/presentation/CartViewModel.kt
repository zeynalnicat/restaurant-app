package com.example.greentasty.feature.dashboard.cart.presentation

import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.core.common.ui
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.domain.model.Order
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderItem
import com.example.greentasty.feature.dashboard.cart.domain.usecase.CancelOrderUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.ChangeItemQuantityUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.DeleteDishUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.EditSubmittedOrderUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.GetOrdersUseCase
import com.example.greentasty.feature.dashboard.cart.domain.usecase.SubmitOrderUseCase
import com.example.greentasty.feature.dashboard.shared.interactor.DishInteractor
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class CartViewModel(
    private val getOrdersUseCase: GetOrdersUseCase,
    private val changeItemQuantityUseCase: ChangeItemQuantityUseCase,
    private val deleteDishUseCase: DeleteDishUseCase,
    private val submitOrderUseCase: SubmitOrderUseCase,
    private val cancelOrderUseCase: CancelOrderUseCase,
    private val editSubmittedOrderUseCase: EditSubmittedOrderUseCase,
    private val sessionManager: SessionManager,
    private val dishInteractor: DishInteractor,
) : BaseViewModel<CartContract.State, CartContract.Intent, CartContract.Effect>(
    CartContract.State()
) {

    init {
        observeSession()
    }


    override suspend fun handleIntent(intent: CartContract.Intent) {
        when (intent) {
            is CartContract.Intent.FetchOrders ->
            {
                setState {
                    copy(filterByReservationId = intent.reservationId)
                }
                fetchOrders()
            }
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

            is CartContract.Intent.EditPreOrder -> {
                val order = currentState.cart.submittedOrders
                    .find { it.reservationId == intent.reservationId } ?: return

                setState {
                    copy(selectedPreOrder = order)
                }

            }

            CartContract.Intent.ClearEditPreOrder -> {
                setState {
                    copy(selectedPreOrder = null)
                }
            }

            is CartContract.Intent.ModifyQuantity -> {
                modifyPreOrder(intent.reservationId, intent.dishId, intent.delta)
            }

            CartContract.Intent.Refresh -> {
                setState {
                    copy(
                        cart = CartModel.EMPTY
                    )
                }
                fetchOrders()
            }

            is CartContract.Intent.AddDish -> {
                addDish(intent.reservationId, intent.locationId)
            }

        }
    }

    private fun observeSession() {
        viewModelScope.launch {
            sessionManager.session.collect { session ->
                if (session.isAuthorized) {
                    fetchOrders()
                } else {
                    setState { copy(cart = CartModel.EMPTY) }
                }
            }
        }
    }

    private suspend fun deleteDish(
        reservationId: String,
        dishId: String,
    ) {

        deleteDishUseCase(DeleteDishUseCase.Params(reservationId, dishId)).onSuccess {
            val orders =
                currentState.cart.draftOrders
            val order = orders
                .find { it.reservationId == reservationId } ?: return@onSuccess

            val dishToRemove = order.items
                .find { it.id == dishId } ?: return@onSuccess

            val newItems = order.items.filter { it.id != dishId }

            if (newItems.isEmpty()) {
                cancelOrder(reservationId, isDraftOrder = true)
                return@onSuccess
            }

            val deducted = dishToRemove.price * dishToRemove.quantity
            val newTotalPrice = (order.totalPrice - deducted).coerceAtLeast(0.0)

            val newOrder = order.copy(
                items = newItems,
                totalPrice = newTotalPrice
            )


            val newOrders = orders.map {
                if (it.reservationId == reservationId) newOrder else it
            }


            setState {
                copy(cart = cart.copy(draftOrders = newOrders))
            }


        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
    }

    private suspend fun decrementQuantity(
        reservationId: String,
        dishId: String,
    ) {
        val orders = currentState.cart.draftOrders
        val order = orders.find { it.reservationId == reservationId } ?: return
        val dish = order.items.find { it.id == dishId } ?: return

        if (dish.quantity - 1 <= 0) {
            deleteDish(reservationId, dishId)
            return
        }

        changeItemQuantity(reservationId, dishId, dish.quantity - 1)
    }


    private suspend fun incrementQuantity(
        reservationId: String,
        dishId: String,
    ) {
        val orders = currentState.cart.draftOrders
        val order = orders.find { it.reservationId == reservationId } ?: return
        val dish = order.items.find { it.id == dishId } ?: return

        changeItemQuantity(reservationId, dishId, dish.quantity + 1)

    }


    private suspend fun changeItemQuantity(
        reservationId: String,
        dishId: String,
        newQuantity: Int
    ) {
        val orders = currentState.cart.draftOrders
        val order = orders.find { it.reservationId == reservationId } ?: return

        changeItemQuantityUseCase(
            ChangeItemQuantityUseCase.Params(reservationId, dishId, newQuantity)
        ).onSuccess { newDish ->
            val newItems = order.items.map {
                if (it.id == dishId) {
                    it.copy(
                        quantity = newDish.quantity
                    )
                } else it
            }
            val newOrder = order.copy(
                items = newItems,
                totalPrice = newItems.sumOf { it.price * it.quantity }
            )
            setState { copy(cart = cart.copy(draftOrders = cart.draftOrders.map { order -> if (order.reservationId == reservationId) newOrder else order })) }
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
    }


    private suspend fun modifyPreOrder(
        reservationId: String,
        dishId: String,
        delta: Int
    ) {
        val preOrder = currentState.selectedPreOrder ?: return
        val dish = preOrder.items.find { it.dishId == dishId } ?: return
        val newQuantity = dish.quantity + delta


        if (newQuantity <= 0) return

        val newOrder = preOrder.copy(
            items = preOrder.items.map {
                if (it.dishId == dishId) it.copy(quantity = newQuantity) else it
            },

            )

        val updatedOrder =
            newOrder.copy(totalPrice = newOrder.items.sumOf { it.price * it.quantity })

        editSubmittedOrderUseCase(
            EditSubmittedOrderUseCase.Params(
                reservationId,
                Order(updatedOrder.items.map { OrderItem(it.dishId, it.quantity) })
            )
        ).onSuccess {
            setState {
                copy(
                    selectedPreOrder = updatedOrder,
                    cart = cart.copy(submittedOrders = cart.submittedOrders.map { order -> if (order.reservationId == reservationId) updatedOrder else order })
                )
            }

        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
    }

    private suspend fun fetchOrders() {
        if (currentState.cart != CartModel.EMPTY && !currentState.isLoading) return
        showLoading()
        setState { copy(isLoading = true) }

        getOrdersUseCase(Unit).onSuccess { cartModel ->

            if(currentState.filterByReservationId.isNotEmpty()){
                val submittedOrder = cartModel.submittedOrders
                    .find { it.reservationId == currentState.filterByReservationId}

                val draftOrder = cartModel.draftOrders
                    .find { it.reservationId == currentState.filterByReservationId}

                if(submittedOrder !=null){
                    setState {
                        copy(cart = cart.copy(submittedOrders = listOf(submittedOrder), draftOrders = emptyList()))
                    }
                }else if(draftOrder != null){
                    setState {
                        copy(cart = cart.copy(draftOrders = listOf(draftOrder), submittedOrders = emptyList()))
                    }
                }
            }else{
                setState {
                    copy(
                        cart = cartModel,
                        isLoading = false
                    )
                }
            }
        }.onFailure {
            setState {
                copy(
                    cart = CartModel.EMPTY,
                )
            }

        }
        setState { copy(isLoading = false) }
        hideLoading()
    }

    private suspend fun submitOrder(reservationId: String) {
        showLoading()
        submitOrderUseCase(SubmitOrderUseCase.Params(reservationId)).onSuccess {
            setState {
                copy(
                    cart = cart.copy(
                        submittedOrders = cart.submittedOrders + it,
                        draftOrders = cart.draftOrders.filter { order -> order.reservationId != reservationId })
                )
            }
            showSuccess(UiText.StringResource(Strings.cart_submit_success))
        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }

    private suspend fun cancelOrder(reservationId: String, isDraftOrder: Boolean = false) {
        showLoading()
        cancelOrderUseCase(CancelOrderUseCase.Params(reservationId)).onSuccess {

            if (isDraftOrder) {
                setState {
                    copy(
                        cart = cart.copy(
                            draftOrders = cart.draftOrders.filter { order -> order.reservationId != reservationId }
                        )
                    )
                }

            } else {
                setState {
                    copy(
                        cart = cart.copy(
                            submittedOrders = cart.submittedOrders.filter { order -> order.reservationId != reservationId }
                        )
                    )
                }
            }

        }.onFailure {
            showError(it.message?.ui() ?: AppErrors.UNKNOWN_ERROR)
        }
        hideLoading()
    }


    private fun addDish(reservationId: String, locationId: String) {
        val draftOrderDishes =
            currentState.cart.draftOrders.find { it.reservationId == reservationId }?.items
                ?: return

        draftOrderDishes.forEach { dish ->
            if (dishInteractor.existInMenu(dish.dishId)) {
                dishInteractor.updateMenu(dish.dishId, dish.quantity)
            } else {
                dishInteractor.addMenu(dish.dishId, dish.quantity)
            }
        }

        sendEffect(
            CartContract.Effect.NavigateMenu(
                reservationId = reservationId,
                locationId = locationId
            )
        )
    }


}
