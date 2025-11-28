package com.example.aissist.data

import androidx.room.*
import java.time.OffsetDateTime
import java.util.Date

@Entity(tableName = "tickets")
data class Tickets(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val description: String,
    val solution: String,
    val ticketNumber: String,
    val assigneeId: Long?,
    val reporterId: Long,
    val rootCauseId: Long,
    val status: TicketStatus,
    val createdAt: Date,
    val updatedAt: Date?
)
