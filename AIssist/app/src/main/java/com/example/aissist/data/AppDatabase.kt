package com.example.aissist.data

import android.content.Context
import androidx.room.*
import com.example.aissist.data.dao.RootCauseDao
import com.example.aissist.data.dao.TicketsDao
import com.example.aissist.data.dao.UsersDao
import androidx.room.TypeConverters

@Database(
    entities = [Tickets::class, Users::class, RootCause::class],
    version = 1,
    exportSchema = false,
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun ticketsDao(): TicketsDao
    abstract fun usersDao(): UsersDao
    abstract fun rootCauseDao(): RootCauseDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "aissist.db"
                ).fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
