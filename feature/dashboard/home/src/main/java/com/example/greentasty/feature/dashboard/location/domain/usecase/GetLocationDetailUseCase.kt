package com.example.greentasty.feature.dashboard.location.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.location.domain.model.LocationDetailModel
import com.example.greentasty.feature.dashboard.location.domain.repository.LocationRepository
import org.koin.core.annotation.Factory

@Factory
class GetLocationDetailUseCase(
    private val locationRepository: LocationRepository
) : BaseUseCase<GetLocationDetailUseCase.Params, Result<LocationDetailModel>>() {


    override suspend fun execute(params: GetLocationDetailUseCase.Params): Result<LocationDetailModel> {
        return locationRepository.getLocationDetail(params.locationId)
    }


    data class Params(
        val locationId: String
    )
}