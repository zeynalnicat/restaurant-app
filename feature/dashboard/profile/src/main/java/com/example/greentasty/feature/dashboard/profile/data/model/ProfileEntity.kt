package com.example.greentasty.feature.dashboard.profile.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "profile")
data class ProfileEntity(
    @PrimaryKey
    val id: Int = 0,
    val firstName: String,
    val lastName: String,
    val email: String,
    val imageBase64: String,
    val role: String,
)
