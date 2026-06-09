package com.example.greentasty.feature.dashboard.home.data.repository

import android.util.Log
import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.BaseRepository
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.core.common.pagination.mapper.toPageModel
import com.example.greentasty.feature.dashboard.home.data.network.HomeApi
import com.example.greentasty.feature.dashboard.home.domain.repository.HomeRepository
import com.example.greentasty.feature.dashboard.shared.data.mapper.toModel
import com.example.greentasty.feature.dashboard.shared.domain.MenuDishModel
import org.koin.core.annotation.Single


@Single
class HomeRepositoryImpl(
    private val homeApi: HomeApi
) : BaseRepository(), HomeRepository {

    override suspend fun fetchPopularDishes(
        page: Int,
        size: Int
    ): Result<Page<MenuDishModel>> {

        return runCatching {

            safeCall {
                val response = homeApi.fetchPopularDishes(page, size)

                Log.e("response", "fetchPopularDishes: $response")

                val data = response.data
                    ?: throw AppException.HttpException(code = 500)

                data.toPageModel { it.toModel().copy(imageUrl = "https://media.istockphoto.com/id/501266025/photo/seekh-kabab-5.jpg?s=612x612&w=0&k=20&c=D6JXEtB4OLF9A91nAfDYLlh507LlbmP_M9PZBoJqD9Q=") }
            }

        }
    }
}