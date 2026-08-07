package com.example.greentasty.core.database.data.network

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.greentasty.core.database.data.model.ReservationEntity

@Dao
interface ReservationDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReservation(reservations: List<ReservationEntity>)

    @Query("SELECT * FROM reservations")
    suspend fun getAllReservations(): List<ReservationEntity>

    @Query("DELETE FROM reservations")
    suspend fun deleteAllReservations()

}