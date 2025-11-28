package com.example.aissist.data

import androidx.room.TypeConverter
import java.util.Date

class Converters {
    // --- Converters for java.util.Date ---
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }

    // --- Converters for TicketStatus (Enum) ---
    // Note: If TicketStatus is not an Enum, adjust this logic accordingly.
    @TypeConverter
    fun fromTicketStatus(value: String): TicketStatus {
        // Convert the string back to the Enum
        return TicketStatus.valueOf(value)
    }

    @TypeConverter
    fun ticketStatusToString(status: TicketStatus): String {
        // Convert the Enum to a String to save in DB
        return status.name
    }
}
