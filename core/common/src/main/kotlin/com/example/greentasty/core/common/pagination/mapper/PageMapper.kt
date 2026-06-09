package com.example.greentasty.core.common.pagination.mapper

import com.example.greentasty.core.common.pagination.Page
import com.example.greentasty.core.common.pagination.PaginationResponseModel

fun <T, R> PaginationResponseModel<T>.toPageModel(
    mapper: (T) -> R
): Page<R> {
    return Page(
        items = content?.map(mapper) ?: emptyList(),
        page = page ?: 0,
        totalPages = totalPages ?: 0,
        isLast = last ?: true,
    )
}