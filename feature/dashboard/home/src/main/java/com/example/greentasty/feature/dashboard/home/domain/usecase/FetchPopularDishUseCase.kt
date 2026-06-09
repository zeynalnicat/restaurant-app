package com.example.greentasty.feature.dashboard.home.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.feature.dashboard.home.domain.repository.HomeRepository
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import org.koin.core.annotation.Factory


@Factory
class FetchPopularDishUseCase(
    private val homeRepository: HomeRepository
) :
    BaseUseCase<FetchPopularDishUseCase.Params, Result<Page<MenuDishModel>>>() {


    override suspend fun execute(params: Params): Result<Page<MenuDishModel>> {
        return homeRepository.fetchPopularDishes(params.page, params.size)
    }


    data class Params(
        val page: Int,
        val size: Int = 10
    )
}