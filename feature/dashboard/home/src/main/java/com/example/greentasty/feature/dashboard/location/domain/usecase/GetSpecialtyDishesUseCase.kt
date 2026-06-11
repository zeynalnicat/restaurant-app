package com.example.greentasty.feature.dashboard.location.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.feature.dashboard.location.domain.repository.LocationRepository
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import org.koin.core.annotation.Factory


@Factory
class GetSpecialtyDishesUseCase(
    private val locationRepository: LocationRepository
) :
    BaseUseCase<GetSpecialtyDishesUseCase.Params, Result<Page<MenuDishModel>>>() {


    override suspend fun execute(params: Params): Result<Page<MenuDishModel>> {
        return locationRepository.getSpecialtyDishes(params.locationId, params.page, params.size)
    }


    data class Params(
        val locationId: String,
        val page: Int,
        val size: Int = 10
    )
}