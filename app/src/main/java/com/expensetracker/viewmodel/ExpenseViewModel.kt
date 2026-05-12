package com.expensetracker.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.expensetracker.database.ExpenseDatabase
import com.expensetracker.model.CategorySummary
import com.expensetracker.model.ExpenseEntity
import com.expensetracker.repository.ExpenseRepository
import kotlinx.coroutines.launch

/**
 * ExpenseViewModel holds and manages UI-related data for expense screens.
 *
 * Extends AndroidViewModel (not ViewModel) to access Application context
 * for initializing the database.
 *
 * Key benefits of ViewModel:
 * - Survives screen rotations (configuration changes)
 * - Separates UI logic from Activity/Fragment
 * - Easy to test independently
 */
class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ExpenseRepository

    // ─── Exposed LiveData ─────────────────────────────────────────────────────

    /** All expenses — observe in ExpenseListActivity */
    val allExpenses: LiveData<List<ExpenseEntity>>

    /** Recent 5 expenses — observe in MainActivity dashboard */
    val recentExpenses: LiveData<List<ExpenseEntity>>

    /** Grand total of all expenses */
    val totalExpenses: LiveData<Double>

    /** LiveData for filtered expenses (by category or search) */
    private val _filteredExpenses = MutableLiveData<List<ExpenseEntity>>()
    val filteredExpenses: LiveData<List<ExpenseEntity>> = _filteredExpenses

    /** Category summaries for charts */
    private val _categorySummaries = MutableLiveData<List<CategorySummary>>()
    val categorySummaries: LiveData<List<CategorySummary>> = _categorySummaries

    /** Current month total */
    private val _currentMonthTotal = MutableLiveData<Double>()
    val currentMonthTotal: LiveData<Double> = _currentMonthTotal

    /** Previous month total */
    private val _previousMonthTotal = MutableLiveData<Double>()
    val previousMonthTotal: LiveData<Double> = _previousMonthTotal

    /** Operation result messages for UI toasts */
    private val _operationResult = MutableLiveData<String>()
    val operationResult: LiveData<String> = _operationResult

    // ─── Initialization ───────────────────────────────────────────────────────

    init {
        // Build the database and repository
        val expenseDao = ExpenseDatabase.getDatabase(application).expenseDao()
        repository = ExpenseRepository(expenseDao)

        // Wire up the LiveData from repository
        allExpenses = repository.allExpenses
        recentExpenses = repository.recentExpenses
        totalExpenses = repository.totalExpenses
    }

    // ─── CRUD Operations ─────────────────────────────────────────────────────

    /**
     * Inserts a new expense.
     * Validates the expense before saving.
     */
    fun insertExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            try {
                repository.insertExpense(expense)
                _operationResult.postValue("Expense added successfully! 🎉")
            } catch (e: Exception) {
                _operationResult.postValue("Failed to add expense: ${e.message}")
            }
        }
    }

    /**
     * Updates an existing expense.
     */
    fun updateExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            try {
                repository.updateExpense(expense)
                _operationResult.postValue("Expense updated successfully!")
            } catch (e: Exception) {
                _operationResult.postValue("Failed to update: ${e.message}")
            }
        }
    }

    /**
     * Deletes an expense.
     */
    fun deleteExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            try {
                repository.deleteExpense(expense)
                _operationResult.postValue("Expense deleted")
            } catch (e: Exception) {
                _operationResult.postValue("Failed to delete: ${e.message}")
            }
        }
    }

    // ─── Filtering ────────────────────────────────────────────────────────────

    /**
     * Filters expenses by category.
     * Pass "All" to reset the filter.
     */
    fun filterByCategory(category: String) {
        viewModelScope.launch {
            if (category == "All") {
                // Observe all expenses
                repository.allExpenses.observeForever { expenses ->
                    _filteredExpenses.postValue(expenses)
                }
            } else {
                repository.getExpensesByCategory(category).observeForever { expenses ->
                    _filteredExpenses.postValue(expenses)
                }
            }
        }
    }

    /**
     * Searches expenses by description text.
     */
    fun searchExpenses(query: String) {
        repository.searchExpenses(query).observeForever { expenses ->
            _filteredExpenses.postValue(expenses)
        }
    }

    // ─── Analytics ────────────────────────────────────────────────────────────

    /**
     * Loads category summaries for the pie chart.
     * Call this when opening the Charts screen.
     */
    fun loadCategorySummaries() {
        viewModelScope.launch {
            try {
                val summaries = repository.getCategorySummaries()
                _categorySummaries.postValue(summaries)
            } catch (e: Exception) {
                _categorySummaries.postValue(emptyList())
            }
        }
    }

    /**
     * Loads monthly totals for comparison widget.
     */
    fun loadMonthlyTotals() {
        viewModelScope.launch {
            _currentMonthTotal.postValue(repository.getCurrentMonthTotal())
            _previousMonthTotal.postValue(repository.getPreviousMonthTotal())
        }
    }

    // ─── Validation ───────────────────────────────────────────────────────────

    /**
     * Validates expense input fields.
     * Returns null if valid, or an error message string if invalid.
     */
    fun validateExpense(
        amountStr: String,
        category: String,
        date: String,
        description: String
    ): String? {
        if (amountStr.isBlank()) return "Amount is required"
        val amount = amountStr.toDoubleOrNull() ?: return "Amount must be a valid number"
        if (amount <= 0) return "Amount must be greater than zero"
        if (category.isBlank() || category == "Select Category") return "Please select a category"
        if (date.isBlank()) return "Please select a date"
        if (description.isBlank()) return "Description is required"
        if (description.length > 200) return "Description too long (max 200 chars)"
        return null // null = valid ✓
    }
}
