package com.example.greentasty.feature.dashboard.book_table.domain

import com.example.greentasty.core.common.BaseUseCase
import org.koin.core.annotation.Factory

@Factory
class FetchRestaurantLocationsUseCase(
    private val repository: BookTableRepository
) : BaseUseCase<Unit, Result<List<LocationModel>>>() {

    override suspend fun execute(params: Unit): Result<List<LocationModel>> {
        return repository.fetchRestaurantLocations()
    }
}