package com.example.greentasty.feature.dashboard.shared.domain.pagination

data class PagingState<T>(

    val items : List<T> = emptyList(),
    val isLast: Boolean = false,
    val page: Int = 0,
    val isLoading: Boolean = false,
    val hasLoaded: Boolean = false,
)