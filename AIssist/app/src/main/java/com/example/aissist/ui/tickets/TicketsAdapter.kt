package com.example.aissist.ui.tickets

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.aissist.data.TicketWithRelations
import com.example.aissist.databinding.ItemTicketBinding

class TicketsAdapter(
    private val onClick: (TicketWithRelations) -> Unit
) : RecyclerView.Adapter<TicketsAdapter.TicketViewHolder>() {

    private val items = mutableListOf<TicketWithRelations>()

    fun submitList(lista: List<TicketWithRelations>) {
        items.clear()
        items.addAll(lista)
        notifyDataSetChanged()
    }

    class TicketViewHolder(val binding: ItemTicketBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TicketViewHolder {
        val binding = ItemTicketBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TicketViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TicketViewHolder, position: Int) {
        val ticket = items[position]
        holder.binding.txtTicketDescription.text = ticket.ticket.description
        holder.binding.txtTicketTitle.text = ticket.ticket.ticketNumber
        holder.binding.root.setOnClickListener { onClick(ticket) }
    }

    override fun getItemCount() = items.size
}
