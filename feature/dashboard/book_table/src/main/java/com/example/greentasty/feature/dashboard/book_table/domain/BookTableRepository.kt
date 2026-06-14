package com.example.greentasty.feature.dashboard.book_table.domain

interface BookTableRepository {

    suspend fun fetchRestaurantLocations(): Result<List<LocationModel>>
}