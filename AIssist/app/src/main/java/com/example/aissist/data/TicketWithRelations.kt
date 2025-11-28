package com.example.aissist.data

import androidx.room.Embedded
import androidx.room.Relation

data class TicketWithRelations(
    @Embedded val ticket: Tickets,

    @Relation(
        parentColumn = "assigneeId",
        entityColumn = "id"
    )
    val assignee: Users?,

    @Relation(
        parentColumn = "reporterId",
        entityColumn = "id"
    )
    val reporter: Users?,

    @Relation(
        parentColumn = "rootCauseId",
        entityColumn = "id"
    )
    val rootCause: RootCause?
)
