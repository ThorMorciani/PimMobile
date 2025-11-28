package com.example.aissist.data

import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.count
import kotlinx.coroutines.launch
import java.time.OffsetDateTime
import java.util.Date

object TicketSeeder {

    fun seed(context: Context) {
        val db = DatabaseInstance.getDatabase(context)
        val ticketsDao = db.ticketsDao()
        val usersDao = db.usersDao()
        val rootCauseDao = db.rootCauseDao()

        CoroutineScope(Dispatchers.IO).launch {
            // Popula Users se estiver vazio
            if (usersDao.getAll().isEmpty()) {
                val users = listOf(
                    Users(
                        name = "Alice",
                        email = "alice@email.com",
                        username = "alice",
                        password = "123",
                        profileId = 1,
                        active = true,
                        createdAt = Date(),
                        updatedAt = Date(),
                        refreshToken = "",
                        refreshTokenExpiryTime = null
                    ),
                    Users(
                        name = "Bob",
                        email = "bob@email.com",
                        username = "bob",
                        password = "123",
                        profileId = 2,
                        active = true,
                        createdAt = Date(),
                        updatedAt = Date(),
                        refreshToken = "",
                        refreshTokenExpiryTime = null
                    )
                )
                users.forEach { usersDao.insert(it) }
            }

            // Popula RootCause se estiver vazio
            if (rootCauseDao.getAll().isEmpty()) {
                val causes = listOf(
                    RootCause(
                        rootCauseName = "Servidor indisponível",
                        criticality = TicketCriticality.HIGH,
                        createdBy = "System",
                        createdAt = Date(),
                        updatedBy = "System",
                        updatedAt = Date(),
                        active = true
                    ),
                    RootCause(
                        rootCauseName = "Erro na aplicação",
                        criticality = TicketCriticality.MEDIUM,
                        createdBy = "System",
                        createdAt = Date(),
                        updatedBy = "System",
                        updatedAt = Date(),
                        active = true
                    )
                )
                causes.forEach { rootCauseDao.insert(it) }
            }

            // Popula Tickets se estiver vazio
            if (ticketsDao.getAllWithRelations().count() == 0) {
                val tickets = listOf(
                    Tickets(
                        description = "Problema no servidor",
                        solution = "Reiniciar serviço",
                        ticketNumber = "TCK-001",
                        reporterId = 1,
                        assigneeId = 2,
                        rootCauseId = 1,
                        status = TicketStatus.OPEN,
                        createdAt = Date(),
                        updatedAt = Date()
                    ),
                    Tickets(
                        description = "Erro na aplicação",
                        solution = "Atualizar versão",
                        ticketNumber = "TCK-002",
                        reporterId = 2,
                        assigneeId = 1,
                        rootCauseId = 2,
                        status = TicketStatus.IN_PROGRESS,
                        createdAt = Date(),
                        updatedAt = Date()
                    )
                )
                tickets.forEach { ticketsDao.insert(it) }
            }
        }
    }
}
