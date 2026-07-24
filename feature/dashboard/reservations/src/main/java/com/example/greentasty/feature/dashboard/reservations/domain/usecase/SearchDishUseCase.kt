package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.OrderDishModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory


@Factory
class SearchDishUseCase(
    private val repository: ReservationsRepository
): BaseUseCase<SearchDishUseCase.Params,Result<List<OrderDishModel>>>() {

    override suspend fun execute(params: Params): Result<List<OrderDishModel>> {
        return repository.searchDish(params.locationId,params.query)
    }




    data class Params(
        val locationId: String,
        val query: String
    )
}