package com.example.aissist.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.OffsetDateTime
import java.util.Date

@Entity(tableName = "users")
data class Users(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val createdAt: Date,
    val name: String,
    val email: String,
    val username: String,
    val password: String,
    val updatedAt: Date,
    val profileId: Long,
    val active: Boolean,
    val refreshToken: String?,
    val refreshTokenExpiryTime: Date?
)
