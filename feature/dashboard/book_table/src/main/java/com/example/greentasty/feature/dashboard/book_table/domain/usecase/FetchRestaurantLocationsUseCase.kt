package com.example.greentasty.feature.dashboard.book_table.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.BookTableRepository
import com.example.greentasty.feature.dashboard.book_table.domain.model.LocationModel
import org.koin.core.annotation.Factory

@Factory
class FetchRestaurantLocationsUseCase(
    private val repository: BookTableRepository
) : BaseUseCase<Unit, Result<List<LocationModel>>>() {

    override suspend fun execute(params: Unit): Result<List<LocationModel>> {
        return repository.fetchRestaurantLocations()
    }
}