package com.example.aissist.data

import android.os.Build
import androidx.annotation.RequiresApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.time.OffsetDateTime
import java.util.Date

object DatabaseSeeder {

    @RequiresApi(Build.VERSION_CODES.O)
    fun seed(db: AppDatabase, scope: CoroutineScope) {

        scope.launch {
            val usersDao = db.usersDao()
            val rootCauseDao = db.rootCauseDao()
            val ticketsDao = db.ticketsDao()

            // Exemplo mínimo
            val userId = 1L
            val rootId = 1L

            usersDao.insert(
                Users(
                    id = userId,
                    name = "John Doe",
                    email = "john@example.com",
                    username = "john",
                    password = "123",
                    profileId = 1,
                    active = true,
                    createdAt = Date(),
                    updatedAt = Date(),
                    refreshToken = null,
                    refreshTokenExpiryTime = null
                )
            )

            rootCauseDao.insert(
                RootCause(
                    id = rootId,
                    rootCauseName = "Falha de servidor",
                    criticality = TicketCriticality.CRITICAL,
                    createdBy = "system",
                    createdAt = Date(),
                    updatedAt = Date(),
                    updatedBy = "system",
                    active = true
                )
            )

            ticketsDao.insert(
                Tickets(
                    description = "Servidor caiu",
                    solution = "",
                    ticketNumber = "TKT-001",
                    assigneeId = userId,
                    reporterId = userId,
                    rootCauseId = rootId,
                    status = TicketStatus.IN_PROGRESS,
                    createdAt = Date(),
                    updatedAt = Date()
                )
            )
        }
    }
}
