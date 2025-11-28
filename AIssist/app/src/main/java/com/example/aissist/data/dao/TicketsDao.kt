package com.example.aissist.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.aissist.data.TicketWithRelations
import com.example.aissist.data.Tickets
import kotlinx.coroutines.flow.Flow

@Dao
interface TicketsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(ticket: Tickets): Long
    // Inside TicketsDao interface
    @Transaction
    @Query("SELECT * FROM tickets")
    fun getAllWithRelations(): Flow<List<TicketWithRelations>>

    @Transaction
    @Query("SELECT * FROM tickets WHERE id = :id")
    suspend fun getTicket(id: Long): TicketWithRelations?
}
