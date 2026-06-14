package com.example.greentasty.core.common.util

import java.text.SimpleDateFormat
import java.util.Locale

object DateTimeUtils {
    private val displayTimeFormat = SimpleDateFormat("h:mm a", Locale.US)
    private val isoTimeFormat = SimpleDateFormat("HH:mm", Locale.US)
    
    /**
     * Converts a display time (e.g., "7:00 PM") to ISO-8601 24h format (e.g., "19:00").
     */
    fun formatToIsoTime(displayTime: String): String {
        return try {
            val date = displayTimeFormat.parse(displayTime)
            if (date != null) isoTimeFormat.format(date) else ""
        } catch (e: Exception) {
            ""
        }
    }
}
