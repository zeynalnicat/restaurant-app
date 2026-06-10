package com.example.greentasty.feature.dashboard.home.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.home.domain.repository.HomeRepository
import com.example.greentasty.feature.dashboard.shared.domain.LocationModel
import org.koin.core.annotation.Factory


@Factory
class FetchLocationsUseCase(private val homeRepository: HomeRepository) :
    BaseUseCase<Unit, Result<List<LocationModel>>>() {
    override suspend fun execute(params: Unit): Result<List<LocationModel>> {
        return homeRepository.fetchLocations()
    }


}