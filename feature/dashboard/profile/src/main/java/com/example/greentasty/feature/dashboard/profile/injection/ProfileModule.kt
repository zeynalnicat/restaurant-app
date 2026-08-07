package com.example.greentasty.feature.dashboard.profile.injection

import android.content.Context
import androidx.room.Room
import com.example.greentasty.feature.dashboard.profile.data.network.local.ProfileDB
import com.example.greentasty.feature.dashboard.profile.data.network.local.ProfileDao
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single


@Module
@ComponentScan("com.example.greentasty.feature.dashboard.profile")
class ProfileModule {


    @Single
    fun provideRoom(context: Context): ProfileDB {
        return Room.databaseBuilder(
            context,
            ProfileDB::class.java,
            "profile_db"
        ).build()

    }

    @Single
    fun provideProfileDao(profileDB: ProfileDB): ProfileDao {
        return profileDB.profileDao()
    }
}