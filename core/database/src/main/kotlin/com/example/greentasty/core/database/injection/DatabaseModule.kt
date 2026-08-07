package com.example.greentasty.core.database.injection

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.room.Room
import com.example.greentasty.core.database.data.network.ReservationDB
import com.example.greentasty.core.database.dataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single


@Module
@ComponentScan("com.example.greentasty.core.database")
class DatabaseModule {

    @Single
    fun provideDataStore(context: Context): DataStore<Preferences> {
        return context.dataStore
    }

    @Single
    @Named("appScope")
    fun provideAppScope(): CoroutineScope {
        return CoroutineScope(SupervisorJob() + Dispatchers.Default)
    }

    @Single
    fun provideReservationDb(context: Context): ReservationDB {
        return Room.databaseBuilder(
            context,
            ReservationDB::class.java,
            "reservations"
        ).build()

    }

    @Single
    fun provideReservationDao(db: ReservationDB) = db.reservationDao()
}
