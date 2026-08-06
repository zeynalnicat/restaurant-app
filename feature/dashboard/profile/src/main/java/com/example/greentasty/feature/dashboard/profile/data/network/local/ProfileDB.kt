package com.example.greentasty.feature.dashboard.profile.data.network.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.greentasty.feature.dashboard.profile.data.model.ProfileEntity

@Database(entities = [ProfileEntity::class], version = 1, exportSchema = true)
abstract class ProfileDB : RoomDatabase() {

    abstract fun profileDao(): ProfileDao
}