package com.example.greentasty.core.common.util

import java.text.SimpleDateFormat
import java.util.Locale

object DateTimeUtils {
    private val displayTimeFormat = SimpleDateFormat("h:mm a", Locale.US)
    private val isoTimeFormat = SimpleDateFormat("HH:mm", Locale.US)
    private val isoDateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    private val displayDateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.US)
    private val shortDisplayDateFormat = SimpleDateFormat("dd MMM", Locale.US)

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

    /**
     * Converts an ISO date (e.g., "2024-10-14") to display format (e.g., "Oct 14, 2024").
     */
    fun formatToDisplayDate(isoDate: String): String {
        return try {
            val date = isoDateFormat.parse(isoDate)
            if (date != null) displayDateFormat.format(date) else isoDate
        } catch (e: Exception) {
            isoDate
        }
    }

    /**
     * Converts an ISO date (e.g., "2024-10-14") to short display format (e.g., "14 Oct").
     */
    fun formatToShortDisplayDate(isoDate: String): String {
        return try {
            val date = isoDateFormat.parse(isoDate)
            if (date != null) shortDisplayDateFormat.format(date) else isoDate
        } catch (e: Exception) {
            isoDate
        }
    }
}
