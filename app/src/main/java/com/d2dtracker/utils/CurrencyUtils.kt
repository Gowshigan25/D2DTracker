package com.d2dtracker.utils

import java.util.Locale

/**
 * Central place for all Indian Rupee (₹) formatting used across the app,
 * so every screen displays amounts consistently.
 */
object CurrencyUtils {

    /** Full amount with Indian digit grouping, e.g. ₹1,23,456.00 */
    fun format(amount: Double): String {
        return "₹" + formatIndianGrouping(amount)
    }

    /** Signed full amount, e.g. +₹500.00 / -₹120.00 — handy for transaction rows. */
    fun formatSigned(amount: Double, isPositive: Boolean): String {
        val sign = if (isPositive) "+" else "-"
        return sign + format(kotlin.math.abs(amount))
    }

    /** Compact amount for tight spaces, e.g. ₹85K, ₹1.25L, ₹1.10Cr. */
    fun formatCompact(amount: Double): String {
        val absAmount = kotlin.math.abs(amount)
        val sign = if (amount < 0) "-" else ""
        return when {
            absAmount >= 10_000_000 -> sign + "₹" + String.format(Locale.getDefault(), "%.2fCr", absAmount / 10_000_000)
            absAmount >= 100_000 -> sign + "₹" + String.format(Locale.getDefault(), "%.2fL", absAmount / 100_000)
            absAmount >= 1_000 -> sign + "₹" + String.format(Locale.getDefault(), "%.1fK", absAmount / 1_000)
            else -> sign + "₹" + String.format(Locale.getDefault(), "%.0f", absAmount)
        }
    }

    /** Indian-style digit grouping (lakh/crore): 1234567.5 -> 12,34,567.50 */
    private fun formatIndianGrouping(amount: Double): String {
        val negative = amount < 0
        val absAmount = kotlin.math.abs(amount)
        val wholePart = absAmount.toLong()
        val fraction = Math.round((absAmount - wholePart) * 100)
        val wholeStr = wholePart.toString()

        val grouped = StringBuilder()
        val length = wholeStr.length
        if (length <= 3) {
            grouped.append(wholeStr)
        } else {
            grouped.append(wholeStr.substring(length - 3))
            var remaining = wholeStr.substring(0, length - 3)
            while (remaining.isNotEmpty()) {
                val chunkLen = if (remaining.length >= 2) 2 else 1
                val start = remaining.length - chunkLen
                grouped.insert(0, remaining.substring(start) + ",")
                remaining = remaining.substring(0, start)
            }
        }
        return "$grouped.${fraction.toString().padStart(2, '0')}"
    }
}
