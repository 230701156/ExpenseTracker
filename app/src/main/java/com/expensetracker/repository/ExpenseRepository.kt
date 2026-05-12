package com.expensetracker.repository

import androidx.lifecycle.LiveData
import com.expensetracker.database.CategoryTotal
import com.expensetracker.database.ExpenseDao
import com.expensetracker.model.CategorySummary
import com.expensetracker.model.ExpenseEntity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * ExpenseRepository is the single source of truth for expense data.
 *
 * It abstracts the data sources (Room local DB + Firebase) from the ViewModel.
 * The ViewModel never directly touches Room or Firebase — it always goes through here.
 *
 * Benefits:
 * - Testable (can mock repository in tests)
 * - Clean separation of concerns
 * - Easy to swap data sources later
 */
class ExpenseRepository(private val expenseDao: ExpenseDao) {

    // Firebase references (optional sync)
    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    // ─── LiveData Observables ─────────────────────────────────────────────────

    /** All expenses as LiveData — UI observes this for automatic updates. */
    val allExpenses: LiveData<List<ExpenseEntity>> = expenseDao.getAllExpenses()

    /** Only the 5 most recent expenses for the dashboard. */
    val recentExpenses: LiveData<List<ExpenseEntity>> = expenseDao.getRecentExpenses()

    /** Running total of all expenses. */
    val totalExpenses: LiveData<Double> = expenseDao.getTotalExpenses()

    // ─── CRUD Operations ─────────────────────────────────────────────────────

    /**
     * Inserts a new expense into Room and optionally syncs to Firebase.
     * Runs on IO dispatcher (background thread) — safe to call from coroutine.
     */
    suspend fun insertExpense(expense: ExpenseEntity) {
        withContext(Dispatchers.IO) {
            val newId = expenseDao.insertExpense(expense)
            // Sync to Firebase if user is logged in
            syncToFirebase(expense.copy(id = newId.toInt()))
        }
    }

    /**
     * Updates an existing expense.
     */
    suspend fun updateExpense(expense: ExpenseEntity) {
        withContext(Dispatchers.IO) {
            expenseDao.updateExpense(expense)
        }
    }

    /**
     * Deletes an expense from Room and Firebase.
     */
    suspend fun deleteExpense(expense: ExpenseEntity) {
        withContext(Dispatchers.IO) {
            expenseDao.deleteExpense(expense)
            // Remove from Firebase if it was synced
            if (expense.firebaseId.isNotEmpty()) {
                deleteFromFirebase(expense.firebaseId)
            }
        }
    }

    // ─── Filter / Search ─────────────────────────────────────────────────────

    /** Returns LiveData for expenses filtered by category. */
    fun getExpensesByCategory(category: String): LiveData<List<ExpenseEntity>> {
        return expenseDao.getExpensesByCategory(category)
    }

    /** Returns LiveData for search results. */
    fun searchExpenses(query: String): LiveData<List<ExpenseEntity>> {
        return expenseDao.searchExpenses(query)
    }

    // ─── Analytics ────────────────────────────────────────────────────────────

    /**
     * Returns a list of CategorySummary objects for charts.
     * Calculates percentage share for each category.
     */
    suspend fun getCategorySummaries(): List<CategorySummary> {
        return withContext(Dispatchers.IO) {
            val categoryTotals: List<CategoryTotal> = expenseDao.getCategoryTotals()
            val grandTotal = categoryTotals.sumOf { it.total }

            if (grandTotal == 0.0) return@withContext emptyList()

            categoryTotals.map { ct ->
                val count = expenseDao.getCountByCategory(ct.category)
                CategorySummary(
                    category = ct.category,
                    totalAmount = ct.total,
                    percentage = ((ct.total / grandTotal) * 100).toFloat(),
                    count = count
                )
            }
        }
    }

    /**
     * Returns total expenses for the current month.
     */
    suspend fun getCurrentMonthTotal(): Double {
        return withContext(Dispatchers.IO) {
            val calendar = java.util.Calendar.getInstance()
            val month = String.format("%02d", calendar.get(java.util.Calendar.MONTH) + 1)
            val year = calendar.get(java.util.Calendar.YEAR).toString()
            val monthYear = "/$month/$year"
            expenseDao.getTotalByMonth(monthYear)
        }
    }

    /**
     * Returns total expenses for the previous month.
     */
    suspend fun getPreviousMonthTotal(): Double {
        return withContext(Dispatchers.IO) {
            val calendar = java.util.Calendar.getInstance()
            calendar.add(java.util.Calendar.MONTH, -1)
            val month = String.format("%02d", calendar.get(java.util.Calendar.MONTH) + 1)
            val year = calendar.get(java.util.Calendar.YEAR).toString()
            val monthYear = "/$month/$year"
            expenseDao.getTotalByMonth(monthYear)
        }
    }

    // ─── Firebase Sync ────────────────────────────────────────────────────────

    /**
     * Syncs an expense to Firebase Firestore under the current user's collection.
     * Fails silently if not authenticated or no internet.
     */
    private fun syncToFirebase(expense: ExpenseEntity) {
        val userId = auth.currentUser?.uid ?: return

        val expenseMap = hashMapOf(
            "amount" to expense.amount,
            "category" to expense.category,
            "date" to expense.date,
            "description" to expense.description,
            "timestamp" to expense.timestamp,
            "localId" to expense.id
        )

        firestore.collection("users")
            .document(userId)
            .collection("expenses")
            .add(expenseMap)
            .addOnSuccessListener { docRef ->
                // Update the local record with the Firebase document ID
                // This allows deletion sync later
            }
            .addOnFailureListener { e ->
                // Silently fail — data is safe in Room
            }
    }

    /**
     * Deletes an expense from Firebase Firestore.
     */
    private fun deleteFromFirebase(firebaseId: String) {
        val userId = auth.currentUser?.uid ?: return

        firestore.collection("users")
            .document(userId)
            .collection("expenses")
            .document(firebaseId)
            .delete()
    }
}
