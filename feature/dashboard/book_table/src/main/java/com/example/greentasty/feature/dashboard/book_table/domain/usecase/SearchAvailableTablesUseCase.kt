package com.example.greentasty.feature.dashboard.book_table.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.BookTableRepository
import com.example.greentasty.feature.dashboard.book_table.domain.model.TableModel
import org.koin.core.annotation.Factory

@Factory
class SearchAvailableTablesUseCase(
    private val repository: BookTableRepository
) : BaseUseCase<SearchAvailableTablesUseCase.Params, Result<List<TableModel>>>() {

    override suspend fun execute(params: Params): Result<List<TableModel>> {
        return repository.searchAvailableTables(
            locationId = params.locationId,
            date = params.date,
            time = params.time,
            guests = params.guests
        )
    }

    data class Params(
        val locationId: String?,
        val date: String,
        val time: String,
        val guests: Int?
    )
}
