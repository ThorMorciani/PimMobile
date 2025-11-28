package com.example.aissist.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aissist.data.DatabaseInstance
import com.example.aissist.data.TicketRepository
import com.example.aissist.data.TicketWithRelations
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TicketsViewModel(private val repository: TicketRepository) : ViewModel() {

    private val _tickets = MutableStateFlow<List<TicketWithRelations>>(emptyList())
    val tickets: StateFlow<List<TicketWithRelations>> = _tickets

    init {
        loadTickets()
    }

    private fun loadTickets() {
        viewModelScope.launch {
            // We must collect the Flow to get the actual list data
            repository.allTickets.collect { list ->
                _tickets.value = list
            }
        }
    }

}

