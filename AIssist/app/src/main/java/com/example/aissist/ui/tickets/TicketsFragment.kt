package com.example.aissist.ui.tickets

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aissist.R
import com.example.aissist.viewmodel.TicketsViewModel
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import com.example.aissist.data.TicketRepository
import com.example.aissist.data.TicketsViewModelFactory
import com.example.aissist.data.AppDatabase

class TicketsFragment : Fragment(R.layout.fragment_tickets) {

    private val viewModel: TicketsViewModel by viewModels {
        // 1. Get the database (Replace 'AppDatabase' with your actual Database class name)
        val database = com.example.aissist.data.AppDatabase.getInstance(requireContext())

        // 2. Create the repository
        val repository = TicketRepository(database.ticketsDao())

        // 3. Use the Factory
        TicketsViewModelFactory(repository)
    }

    private lateinit var adapter: TicketsAdapter
    private lateinit var rvTickets: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvTickets = view.findViewById(R.id.rvTickets)
        rvTickets.layoutManager = LinearLayoutManager(requireContext())

        adapter = TicketsAdapter { ticket ->
            val action = TicketsFragmentDirections
                .actionTicketsFragmentToTicketDetailsFragment(ticket.ticket.id)
            findNavController().navigate(action)
        }
        rvTickets.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.tickets.collect { tickets ->
                    android.util.Log.d("DEBUG_LIST", "Received tickets list size: ${tickets.size}")
                    adapter.submitList(tickets)
                }
            }
        }
    }
}
