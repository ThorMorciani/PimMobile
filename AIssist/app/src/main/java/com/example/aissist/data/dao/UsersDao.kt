package com.example.aissist.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.aissist.data.Users

@Dao
interface UsersDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: Users): Long

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUser(id: Long): Users?

    @Query("SELECT * FROM users")
    suspend fun getAll(): List<Users>
}