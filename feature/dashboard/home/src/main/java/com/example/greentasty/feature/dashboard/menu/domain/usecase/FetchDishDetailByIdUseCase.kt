package com.example.greentasty.feature.dashboard.menu.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.menu.domain.model.DishDetailsModel
import com.example.greentasty.feature.dashboard.menu.domain.repository.MenuRepository
import org.koin.core.annotation.Factory


@Factory
class FetchDishDetailByIdUseCase(
    private val repository: MenuRepository
) : BaseUseCase<FetchDishDetailByIdUseCase.Params, Result<DishDetailsModel>>() {

    override suspend fun execute(params: Params): Result<DishDetailsModel> {
        return repository.fetchDishDetailById(params.id)
    }


    data class Params(
        val id: String
    )
}