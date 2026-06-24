package com.example.greentasty.core.common.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object TimeUtils {
    fun generateTimeSlots(selectedDate: String): List<String> {
        val times = mutableListOf<String>()
        val formatter = SimpleDateFormat("h:mm a", Locale.US)
        val todayStr = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val isToday = selectedDate.isEmpty() || selectedDate == todayStr

        val calendar = Calendar.getInstance().apply {
            if (isToday) {
                // Show times after current time with proper 30-minute intervals
                val minutes = get(Calendar.MINUTE)
                if (minutes < 30) {
                    set(Calendar.MINUTE, 30)
                } else {
                    add(Calendar.HOUR_OF_DAY, 1)
                    set(Calendar.MINUTE, 0)
                }
            } else {
                // Show all timeslots while restaurant is open (Assuming 9:00 AM - 12:00 AM)
                set(Calendar.HOUR_OF_DAY, 9)
                set(Calendar.MINUTE, 0)
            }
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        // Restaurant closes at 12:00 AM, last reservation at 11:00 PM
        val endCalendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        if (calendar.after(endCalendar)) return emptyList()

        while (calendar.before(endCalendar) || (calendar == endCalendar)) {
            times.add(formatter.format(calendar.time))
            calendar.add(Calendar.MINUTE, 30)
        }
        return times
    }
}
