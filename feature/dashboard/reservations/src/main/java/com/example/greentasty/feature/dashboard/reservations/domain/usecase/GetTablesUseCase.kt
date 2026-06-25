package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.TableModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class GetTablesUseCase(private val repository: ReservationsRepository) :
    BaseUseCase<String, Result<List<TableModel>>>() {
    override suspend fun execute(params: String): Result<List<TableModel>> {
        return repository.getTables(params)
    }
}
