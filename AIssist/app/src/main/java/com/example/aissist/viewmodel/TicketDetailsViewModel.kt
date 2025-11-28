package com.example.aissist.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.aissist.data.DatabaseInstance
import com.example.aissist.data.TicketWithRelations
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TicketDetailsViewModel(context: Context, ticketId: Long) : ViewModel() {

    private val ticketsDao = DatabaseInstance.getDatabase(context).ticketsDao()

    private val _ticket = MutableStateFlow<TicketWithRelations?>(null)
    val ticket: StateFlow<TicketWithRelations?> = _ticket

    init {
        loadTicket(ticketId)
    }

    private fun loadTicket(id: Long) {
        viewModelScope.launch {
            val ticketWithRelations = ticketsDao.getTicket(id)
            _ticket.value = ticketWithRelations
        }
    }

    // Factory para passar o ticketId e contexto
    class Factory(private val context: Context, private val ticketId: Long) :
        ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(TicketDetailsViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return TicketDetailsViewModel(context, ticketId) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
