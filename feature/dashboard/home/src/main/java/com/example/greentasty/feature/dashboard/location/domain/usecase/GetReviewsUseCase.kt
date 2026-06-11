package com.example.greentasty.feature.dashboard.location.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.feature.dashboard.location.domain.repository.LocationRepository
import com.example.greentasty.feature.dashboard.shared.domain.ReviewModel
import org.koin.core.annotation.Factory


@Factory
class GetReviewsUseCase(
    private val locationRepository: LocationRepository
) : BaseUseCase<GetReviewsUseCase.Params, Result<Page<ReviewModel>>>() {


    override suspend fun execute(params: Params): Result<Page<ReviewModel>> {
        return locationRepository.getReviews(
            params.locationId,
            params.type,
            params.page,
            params.size,
            params.sortBy
        )
    }


    data class Params(
        val locationId: String,
        val type: String,
        val page: Int,
        val sortBy: String,
        val size: Int =2 ,

        )
}