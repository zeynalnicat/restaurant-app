package com.example.greentasty.feature.dashboard.menu.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.core.common.pagination.mapper.toPageModel
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.menu.domain.model.DishDetailsModel
import com.example.greentasty.feature.dashboard.menu.domain.network.MenuApi
import com.example.greentasty.feature.dashboard.menu.domain.repository.MenuRepository
import com.example.greentasty.feature.dashboard.shared.data.mapper.toModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import org.koin.core.annotation.Single


@Single
class MenuRepositoryImpl(
    private val menuApi: MenuApi
) : BaseRepository(), MenuRepository {

    override suspend fun fetchMenuDishes(
        page: Int,
        size: Int
    ): Result<Page<MenuDishModel>> {
        return runCatching {
            safeCall {
                val response = menuApi.fetchMenuDishes(page, size)

                val data = response.data
                    ?: throw AppException.HttpException(code = 500)

                data.toPageModel {
                    it.toModel()
                        .copy(imageUrl = "https://media.istockphoto.com/id/501266025/photo/seekh-kabab-5.jpg?s=612x612&w=0&k=20&c=D6JXEtB4OLF9A91nAfDYLlh507LlbmP_M9PZBoJqD9Q=")
                }
            }
        }
    }

    override suspend fun fetchDishDetailById(id: String): Result<DishDetailsModel> {
        return safeResult {
            DishDetailsModel.mock
        }
    }


}