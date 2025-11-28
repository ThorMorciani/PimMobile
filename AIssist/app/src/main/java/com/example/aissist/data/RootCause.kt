package com.example.aissist.data

import androidx.room.*
import java.time.OffsetDateTime
import java.util.Date

@Entity(tableName = "root_causes")
data class RootCause(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "rootCause") val rootCauseName: String,
    val criticality: TicketCriticality,
    val createdAt: Date,
    val createdBy: String,
    val updatedAt: Date,
    val updatedBy: String,
    val active: Boolean
)
