package com.expensetracker.model

/**
 * CategorySummary holds aggregated expense data per category.
 * Used for pie charts and bar charts in the analytics screen.
 */
data class CategorySummary(
    val category: String,
    val totalAmount: Double,
    val percentage: Float,
    val count: Int
)

/**
 * MonthlySummary holds aggregated expense data per month.
 * Used for the monthly trend line chart.
 */
data class MonthlySummary(
    val month: String,       // e.g., "Jan 2024"
    val totalAmount: Double,
    val monthIndex: Int      // 0-11 for chart x-axis
)
