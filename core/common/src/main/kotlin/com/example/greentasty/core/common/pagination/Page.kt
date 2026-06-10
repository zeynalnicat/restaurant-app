package com.example.greentasty.core.common.pagination

data class Page<T>(
    val items: List<T>,
    val page: Int,
    val totalPages: Int,
    val isLast: Boolean

)
