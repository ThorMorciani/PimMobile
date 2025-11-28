package com.example.aissist.ui.tickets

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import androidx.lifecycle.lifecycleScope
import com.example.aissist.R
import com.example.aissist.viewmodel.TicketDetailsViewModel
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class TicketDetailsFragment : Fragment(R.layout.fragment_ticket_details) {

    private val args: TicketDetailsFragmentArgs by navArgs()

    private val viewModel: TicketDetailsViewModel by viewModels {
        TicketDetailsViewModel.Factory(requireContext(), args.ticketId)
    }

    private lateinit var tvDescription: TextView
    private lateinit var tvSolution: TextView
    private lateinit var tvAssignee: TextView
    private lateinit var tvReporter: TextView
    private lateinit var tvRoot: TextView
    private lateinit var tvStatus: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializa os TextViews
        tvDescription = view.findViewById(R.id.tvDescription)
        tvSolution = view.findViewById(R.id.tvSolution)
        tvAssignee = view.findViewById(R.id.tvAssignee)
        tvReporter = view.findViewById(R.id.tvReporter)
        tvRoot = view.findViewById(R.id.tvRoot)
        tvStatus = view.findViewById(R.id.tvStatus)

        // Observa o ticket e atualiza a UI
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.ticket.collect { ticket ->
                ticket?.let {
                    tvDescription.text = it.ticket.description
                    tvSolution.text = it.ticket.solution
                    tvAssignee.text = it.assignee?.name ?: "Sem responsável"
                    tvReporter.text = it.reporter?.name ?: "Sem repórter"
                    tvRoot.text = it.rootCause?.rootCauseName ?: "Sem causa raiz"
                    tvStatus.text = it.ticket.status.name
                }
            }
        }
    }
}
