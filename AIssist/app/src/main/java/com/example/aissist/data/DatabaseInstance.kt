package com.example.aissist.data

import android.content.Context
import androidx.room.Room

object DatabaseInstance {

    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "aissist.db"
            )
                .fallbackToDestructiveMigration() // pode remover se quiser
                .build()
            INSTANCE = instance
            instance
        }
    }
}
