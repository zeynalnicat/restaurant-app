package com.example.greentasty.feature.dashboard.profile.data.network.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.greentasty.feature.dashboard.profile.data.model.ProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProfileDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: ProfileEntity): Long

    @Query("SELECT * FROM profile")
    fun getProfile(): Flow<ProfileEntity?>

    @Query("DELETE FROM profile")
    suspend fun deleteProfile()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateProfile(profile: ProfileEntity)
}