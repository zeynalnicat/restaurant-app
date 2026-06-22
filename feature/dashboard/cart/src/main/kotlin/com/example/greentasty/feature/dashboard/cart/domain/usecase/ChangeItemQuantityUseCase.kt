package com.example.greentasty.feature.dashboard.cart.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.cart.domain.model.CartDishModel
import com.example.greentasty.feature.dashboard.cart.domain.repository.CartRepository
import org.koin.core.annotation.Factory


@Factory
class ChangeItemQuantityUseCase(
    private val repository: CartRepository
) : BaseUseCase<ChangeItemQuantityUseCase.Params, Result<CartDishModel>>() {
    override suspend fun execute(params: Params): Result<CartDishModel> {
        return repository.modifyQuantity(params.reservationId, params.itemId, params.quantity)
    }


    data class Params(
        val reservationId: String,
        val itemId: String,
        val quantity: Int,
    )


}