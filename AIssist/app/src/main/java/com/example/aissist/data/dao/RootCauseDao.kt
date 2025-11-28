package com.example.aissist.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.aissist.data.RootCause

@Dao
interface RootCauseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(rootCause: RootCause): Long

    @Query("SELECT * FROM root_causes WHERE id = :id")
    suspend fun getRootCause(id: Long): RootCause?

    @Query("SELECT * FROM root_causes")
    suspend fun getAll(): List<RootCause>
}