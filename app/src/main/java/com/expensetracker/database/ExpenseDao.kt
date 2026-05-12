package com.expensetracker.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.expensetracker.model.ExpenseEntity

/**
 * ExpenseDao provides all database operations for expenses.
 * Room generates the implementation automatically at compile time.
 */
@Dao
interface ExpenseDao {

    // ─── INSERT ───────────────────────────────────────────────────────────────

    /**
     * Inserts a new expense. If a conflict occurs, it replaces the old record.
     * Returns the new row ID.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: ExpenseEntity): Long

    // ─── UPDATE ───────────────────────────────────────────────────────────────

    /** Updates an existing expense matched by its primary key (id). */
    @Update
    suspend fun updateExpense(expense: ExpenseEntity)

    // ─── DELETE ───────────────────────────────────────────────────────────────

    /** Deletes a specific expense by its entity object. */
    @Delete
    suspend fun deleteExpense(expense: ExpenseEntity)

    /** Deletes ALL expenses from the table (use with caution). */
    @Query("DELETE FROM expenses")
    suspend fun deleteAllExpenses()

    // ─── SELECT ALL ───────────────────────────────────────────────────────────

    /**
     * Returns all expenses ordered by timestamp descending (newest first).
     * LiveData automatically notifies observers when data changes.
     */
    @Query("SELECT * FROM expenses ORDER BY timestamp DESC")
    fun getAllExpenses(): LiveData<List<ExpenseEntity>>

    /**
     * Returns all expenses as a plain list (for one-time reads in coroutines).
     */
    @Query("SELECT * FROM expenses ORDER BY timestamp DESC")
    suspend fun getAllExpensesList(): List<ExpenseEntity>

    // ─── SELECT RECENT ────────────────────────────────────────────────────────

    /** Returns the 5 most recent expenses for the dashboard. */
    @Query("SELECT * FROM expenses ORDER BY timestamp DESC LIMIT 5")
    fun getRecentExpenses(): LiveData<List<ExpenseEntity>>

    // ─── TOTALS ───────────────────────────────────────────────────────────────

    /** Returns the sum of all expense amounts. Returns 0.0 if no expenses. */
    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM expenses")
    fun getTotalExpenses(): LiveData<Double>

    /** Returns total for a specific category. */
    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM expenses WHERE category = :category")
    suspend fun getTotalByCategory(category: String): Double

    // ─── FILTER BY CATEGORY ───────────────────────────────────────────────────

    /** Returns all expenses filtered by a specific category. */
    @Query("SELECT * FROM expenses WHERE category = :category ORDER BY timestamp DESC")
    fun getExpensesByCategory(category: String): LiveData<List<ExpenseEntity>>

    // ─── FILTER BY MONTH ──────────────────────────────────────────────────────

    /**
     * Returns expenses where the date string contains the given month/year.
     * Date format is "dd/MM/yyyy", so monthYear would be "/01/2024" for January 2024.
     */
    @Query("SELECT * FROM expenses WHERE date LIKE '%' || :monthYear ORDER BY timestamp DESC")
    fun getExpensesByMonth(monthYear: String): LiveData<List<ExpenseEntity>>

    /** Total amount for a specific month. */
    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM expenses WHERE date LIKE '%' || :monthYear")
    suspend fun getTotalByMonth(monthYear: String): Double

    // ─── ANALYTICS QUERIES ────────────────────────────────────────────────────

    /** Returns category names and their total amounts for pie chart. */
    @Query("SELECT category, SUM(amount) as total FROM expenses GROUP BY category ORDER BY total DESC")
    suspend fun getCategoryTotals(): List<CategoryTotal>

    /** Returns count of expenses per category. */
    @Query("SELECT COUNT(*) FROM expenses WHERE category = :category")
    suspend fun getCountByCategory(category: String): Int

    // ─── SEARCH ───────────────────────────────────────────────────────────────

    /** Searches expenses by description (case-insensitive). */
    @Query("SELECT * FROM expenses WHERE description LIKE '%' || :query || '%' ORDER BY timestamp DESC")
    fun searchExpenses(query: String): LiveData<List<ExpenseEntity>>
}

/**
 * Helper data class for the getCategoryTotals query result.
 * Room maps query columns to this class automatically.
 */
data class CategoryTotal(
    val category: String,
    val total: Double
)
