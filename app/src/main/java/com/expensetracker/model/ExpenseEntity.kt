package com.expensetracker.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * ExpenseEntity represents a single expense record in the local Room database.
 * Each field maps to a column in the "expenses" table.
 */
@Entity(tableName = "expenses")
data class ExpenseEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    /** Amount of the expense (e.g., 250.00) */
    val amount: Double,

    /** Category: Food, Travel, Shopping, Bills, Entertainment, Others */
    val category: String,

    /** Date stored as a formatted string "dd/MM/yyyy" */
    val date: String,

    /** Optional description or note about the expense */
    val description: String,

    /** Timestamp for sorting (System.currentTimeMillis()) */
    val timestamp: Long = System.currentTimeMillis(),

    /** Firebase document ID for sync (empty if not synced) */
    val firebaseId: String = ""
)
