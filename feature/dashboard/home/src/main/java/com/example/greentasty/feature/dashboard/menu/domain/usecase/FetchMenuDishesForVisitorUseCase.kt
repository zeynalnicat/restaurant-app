package com.example.greentasty.feature.dashboard.menu.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.feature.dashboard.menu.domain.repository.MenuRepository
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import org.koin.core.annotation.Factory


@Factory
class FetchMenuDishesForVisitorUseCase(
    val repository: MenuRepository
) : BaseUseCase<FetchMenuDishesForVisitorUseCase.Params, Result<Page<MenuDishModel>>>() {
    override suspend fun execute(params: Params): Result<Page<MenuDishModel>> {
        return repository.fetchMenuDishesForVisitor(params.page, params.size)
    }


    data class Params(
        val page: Int,
        val size: Int = 10
    )


}