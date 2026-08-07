package com.example.greentasty.core.database.data.network

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.greentasty.core.database.data.model.ReservationEntity

@Database(entities = [ReservationEntity::class], version = 1, exportSchema = false)
abstract class ReservationDB: RoomDatabase() {

    abstract fun reservationDao(): ReservationDao
}