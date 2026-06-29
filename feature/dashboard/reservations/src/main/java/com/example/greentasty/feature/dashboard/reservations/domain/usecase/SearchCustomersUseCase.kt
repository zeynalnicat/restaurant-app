package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.CustomerModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class SearchCustomersUseCase(
    private val repository: ReservationsRepository,
) : BaseUseCase<String, Result<List<CustomerModel>>>() {

    override suspend fun execute(params: String): Result<List<CustomerModel>> {
        return repository.searchCustomers(params)
    }
}
