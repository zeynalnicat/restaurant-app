package com.example.greentasty.feature.dashboard.book_table.data

import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.book_table.domain.BookTableRepository
import com.example.greentasty.feature.dashboard.book_table.domain.LocationModel
import org.koin.core.annotation.Single

@Single
class BookTableRepositoryImpl(
    private val apiService: BookTableApi
) : BaseRepository(), BookTableRepository {
    override suspend fun fetchRestaurantLocations(): Result<List<LocationModel>> {
        return safeResult {
            apiService.fetchRestaurantLocations().data?.map { it.toModel() } ?: emptyList()
        }
    }
}