package com.example.greentasty.feature.dashboard.menu.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.feature.dashboard.menu.domain.model.DishSortType
import com.example.greentasty.feature.dashboard.menu.domain.model.DishType
import com.example.greentasty.feature.dashboard.menu.domain.repository.MenuRepository
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import org.koin.core.annotation.Factory


@Factory
class FetchMenuDishesUseCase(
    private val menuRepository: MenuRepository
) :
    BaseUseCase<FetchMenuDishesUseCase.Params, Result<Page<MenuDishModel>>>() {


    override suspend fun execute(params: Params): Result<Page<MenuDishModel>> {
        return menuRepository.fetchMenuDishes(
            params.dishType,
            params.sortType,
            params.locationId,
            params.page,
            params.size
        )
    }


    data class Params(
        val dishType: DishType,
        val sortType: DishSortType,
        val locationId: String,
        val page: Int,
        val size: Int = 10,
    )
}