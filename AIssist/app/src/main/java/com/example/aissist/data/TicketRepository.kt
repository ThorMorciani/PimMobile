package com.example.aissist.data

import com.example.aissist.data.dao.TicketsDao
import kotlinx.coroutines.flow.Flow

class TicketRepository(private val ticketDao: TicketsDao) {

    // ✅ Correct: Returns a Flow stream that the ViewModel can collect
    val allTickets: Flow<List<TicketWithRelations>> = ticketDao.getAllWithRelations()

    // Insert a new ticket
    suspend fun insert(ticket: Tickets) {
        ticketDao.insert(ticket)
    }
}
