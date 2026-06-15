package com.example.greentasty.feature.dashboard.book_table.domain.model

data class TableModel(
    val tableId: String,
    val tableNumber: Int,
    val capacity: Int,
    val locationAddress: String,
    val imageUrl: String,
    val date: String,
    val availableSlots: List<TimeSlotModel>
)