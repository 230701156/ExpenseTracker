package com.expensetracker.utils

import java.text.NumberFormat
import java.util.Locale

/**
 * CurrencyUtils provides currency formatting helpers.
 */
object CurrencyUtils {
    private val indianFormat = NumberFormat.getCurrencyInstance(Locale("en", "IN"))

    fun format(amount: Double): String = indianFormat.format(amount)

    fun formatShort(amount: Double): String {
        return when {
            amount >= 100_000 -> "₹${String.format("%.1f", amount / 100_000)}L"
            amount >= 1_000   -> "₹${String.format("%.1f", amount / 1_000)}K"
            else              -> indianFormat.format(amount)
        }
    }
}

/**
 * CategoryUtils centralises category-related constants.
 */
object CategoryUtils {

    val ALL_CATEGORIES = listOf(
        "Food & Dining",
        "Travel & Transport",
        "Shopping",
        "Bills & Utilities",
        "Entertainment",
        "Health & Medical",
        "Education",
        "Others"
    )

    val CATEGORY_ICONS = mapOf(
        "Food & Dining"       to "🍽️",
        "Travel & Transport"  to "✈️",
        "Shopping"            to "🛍️",
        "Bills & Utilities"   to "💡",
        "Entertainment"       to "🎬",
        "Health & Medical"    to "🏥",
        "Education"           to "📚",
        "Others"              to "📦"
    )

    val CATEGORY_COLORS = mapOf(
        "Food & Dining"       to "#FF6B6B",
        "Travel & Transport"  to "#4ECDC4",
        "Shopping"            to "#45B7D1",
        "Bills & Utilities"   to "#96CEB4",
        "Entertainment"       to "#F7DC6F",
        "Health & Medical"    to "#DDA0DD",
        "Education"           to "#98D8C8",
        "Others"              to "#F0A07A"
    )

    fun getIcon(category: String) = CATEGORY_ICONS[category] ?: "💰"
    fun getColor(category: String) = CATEGORY_COLORS[category] ?: "#6C63FF"
}

/**
 * DateUtils provides date formatting helpers.
 */
object DateUtils {
    fun getCurrentMonthYear(): String {
        val cal = java.util.Calendar.getInstance()
        val months = listOf("Jan","Feb","Mar","Apr","May","Jun",
            "Jul","Aug","Sep","Oct","Nov","Dec")
        return "${months[cal.get(java.util.Calendar.MONTH)]} ${cal.get(java.util.Calendar.YEAR)}"
    }

    fun getPreviousMonthYear(): String {
        val cal = java.util.Calendar.getInstance()
        cal.add(java.util.Calendar.MONTH, -1)
        val months = listOf("Jan","Feb","Mar","Apr","May","Jun",
            "Jul","Aug","Sep","Oct","Nov","Dec")
        return "${months[cal.get(java.util.Calendar.MONTH)]} ${cal.get(java.util.Calendar.YEAR)}"
    }
}
