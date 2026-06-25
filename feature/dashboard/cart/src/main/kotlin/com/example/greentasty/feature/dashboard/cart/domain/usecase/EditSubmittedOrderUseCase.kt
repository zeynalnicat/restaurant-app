package com.example.greentasty.feature.dashboard.cart.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.cart.domain.model.Order
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderModel
import com.example.greentasty.feature.dashboard.cart.domain.repository.CartRepository
import org.koin.core.annotation.Factory


@Factory
class EditSubmittedOrderUseCase(
    private val cartRepository: CartRepository
) : BaseUseCase<EditSubmittedOrderUseCase.Params, Result<OrderModel>>() {
    override suspend fun execute(params: Params): Result<OrderModel> {
        return cartRepository.editSubmittedOrder(params.reservationId, params.orderRequestModel)
    }


    data class Params(
        val reservationId: String,
        val orderRequestModel: Order,
    )
}