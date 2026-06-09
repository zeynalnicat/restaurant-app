package com.example.greentasty.core.common.pagination

data class PaginationState<T>(
    val items: List<T> = emptyList(),
    val page: Int = 0,
    val isLast: Boolean = false,
    val isLoading: Boolean = false
)