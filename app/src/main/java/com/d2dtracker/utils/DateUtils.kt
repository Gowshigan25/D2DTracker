package com.d2dtracker.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateUtils {
    fun formatDate(timeMs: Long, format: String = "MMM dd, yyyy"): String {
        return SimpleDateFormat(format, Locale.getDefault()).format(Date(timeMs))
    }

    fun formatTime(timeMs: Long, format: String = "HH:mm"): String {
        return SimpleDateFormat(format, Locale.getDefault()).format(Date(timeMs))
    }

    fun formatDateTime(timeMs: Long, format: String = "MMM dd, yyyy HH:mm"): String {
        return SimpleDateFormat(format, Locale.getDefault()).format(Date(timeMs))
    }

    fun getCurrentDateMs(): Long = System.currentTimeMillis()

    fun getDayStartMs(dateMs: Long = System.currentTimeMillis()): Long {
        val calendar = java.util.Calendar.getInstance()
        calendar.timeInMillis = dateMs
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 0)
        calendar.set(java.util.Calendar.MINUTE, 0)
        calendar.set(java.util.Calendar.SECOND, 0)
        return calendar.timeInMillis
    }

    fun getDayEndMs(dateMs: Long = System.currentTimeMillis()): Long {
        val calendar = java.util.Calendar.getInstance()
        calendar.timeInMillis = dateMs
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 23)
        calendar.set(java.util.Calendar.MINUTE, 59)
        calendar.set(java.util.Calendar.SECOND, 59)
        return calendar.timeInMillis
    }

    fun getMonthStartMs(): Long {
        val calendar = java.util.Calendar.getInstance()
        calendar.set(java.util.Calendar.DAY_OF_MONTH, 1)
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 0)
        calendar.set(java.util.Calendar.MINUTE, 0)
        calendar.set(java.util.Calendar.SECOND, 0)
        return calendar.timeInMillis
    }

    fun getMonthEndMs(): Long {
        val calendar = java.util.Calendar.getInstance()
        calendar.set(java.util.Calendar.DAY_OF_MONTH, calendar.getActualMaximum(java.util.Calendar.DAY_OF_MONTH))
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 23)
        calendar.set(java.util.Calendar.MINUTE, 59)
        calendar.set(java.util.Calendar.SECOND, 59)
        return calendar.timeInMillis
    }

    fun getYearStartMs(): Long {
        val calendar = java.util.Calendar.getInstance()
        calendar.set(java.util.Calendar.DAY_OF_YEAR, 1)
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 0)
        calendar.set(java.util.Calendar.MINUTE, 0)
        calendar.set(java.util.Calendar.SECOND, 0)
        return calendar.timeInMillis
    }

    fun getYearEndMs(): Long {
        val calendar = java.util.Calendar.getInstance()
        calendar.set(java.util.Calendar.MONTH, 11)
        calendar.set(java.util.Calendar.DAY_OF_MONTH, 31)
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 23)
        calendar.set(java.util.Calendar.MINUTE, 59)
        calendar.set(java.util.Calendar.SECOND, 59)
        return calendar.timeInMillis
    }

    /** Day-of-month for "today" (1-based). */
    fun getCurrentDayOfMonth(): Int {
        val calendar = java.util.Calendar.getInstance()
        return calendar.get(java.util.Calendar.DAY_OF_MONTH)
    }

    /** Total number of days in the current month (28-31). */
    fun getDaysInCurrentMonth(): Int {
        val calendar = java.util.Calendar.getInstance()
        return calendar.getActualMaximum(java.util.Calendar.DAY_OF_MONTH)
    }

    /** Days left in the current month, including today. */
    fun getDaysRemainingInMonth(): Int {
        return getDaysInCurrentMonth() - getCurrentDayOfMonth() + 1
    }

    /** Full readable date, e.g. "Friday, 19 December 2026". */
    fun getFullReadableDate(timeMs: Long = System.currentTimeMillis()): String {
        return SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(Date(timeMs))
    }

    /** Current clock time with AM/PM, e.g. "04:29 PM". */
    fun getReadableTime(timeMs: Long = System.currentTimeMillis()): String {
        return SimpleDateFormat("hh:mm:ss a", Locale.getDefault()).format(Date(timeMs))
    }

    fun isSameDay(timeMs1: Long, timeMs2: Long): Boolean {
        val cal1 = java.util.Calendar.getInstance()
        cal1.timeInMillis = timeMs1
        val cal2 = java.util.Calendar.getInstance()
        cal2.timeInMillis = timeMs2
        return cal1.get(java.util.Calendar.DAY_OF_YEAR) == cal2.get(java.util.Calendar.DAY_OF_YEAR) &&
               cal1.get(java.util.Calendar.YEAR) == cal2.get(java.util.Calendar.YEAR)
    }

    fun minutesBetween(startMs: Long, endMs: Long): Long {
        return (endMs - startMs) / 1000 / 60
    }

    fun hoursBetween(startMs: Long, endMs: Long): Long {
        return minutesBetween(startMs, endMs) / 60
    }

    fun daysBetween(startMs: Long, endMs: Long): Long {
        return hoursBetween(startMs, endMs) / 24
    }
}
