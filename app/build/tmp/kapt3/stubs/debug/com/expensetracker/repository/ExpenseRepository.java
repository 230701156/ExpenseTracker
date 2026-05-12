package com.expensetracker.repository;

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
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0007H\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u001a\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010 \u001a\u00020\u001aJ\u000e\u0010!\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u0016\u0010\"\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0017J\u001a\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010$\u001a\u00020\u001aJ\u0010\u0010%\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0016\u0010&\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0017R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\n\u00a8\u0006\'"}, d2 = {"Lcom/expensetracker/repository/ExpenseRepository;", "", "expenseDao", "Lcom/expensetracker/database/ExpenseDao;", "(Lcom/expensetracker/database/ExpenseDao;)V", "allExpenses", "Landroidx/lifecycle/LiveData;", "", "Lcom/expensetracker/model/ExpenseEntity;", "getAllExpenses", "()Landroidx/lifecycle/LiveData;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "recentExpenses", "getRecentExpenses", "totalExpenses", "", "getTotalExpenses", "deleteExpense", "", "expense", "(Lcom/expensetracker/model/ExpenseEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFromFirebase", "firebaseId", "", "getCategorySummaries", "Lcom/expensetracker/model/CategorySummary;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentMonthTotal", "getExpensesByCategory", "category", "getPreviousMonthTotal", "insertExpense", "searchExpenses", "query", "syncToFirebase", "updateExpense", "app_debug"})
public final class ExpenseRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.expensetracker.database.ExpenseDao expenseDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.firestore.FirebaseFirestore firestore = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.auth.FirebaseAuth auth = null;
    
    /**
     * All expenses as LiveData — UI observes this for automatic updates.
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> allExpenses = null;
    
    /**
     * Only the 5 most recent expenses for the dashboard.
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> recentExpenses = null;
    
    /**
     * Running total of all expenses.
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Double> totalExpenses = null;
    
    public ExpenseRepository(@org.jetbrains.annotations.NotNull()
    com.expensetracker.database.ExpenseDao expenseDao) {
        super();
    }
    
    /**
     * All expenses as LiveData — UI observes this for automatic updates.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> getAllExpenses() {
        return null;
    }
    
    /**
     * Only the 5 most recent expenses for the dashboard.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> getRecentExpenses() {
        return null;
    }
    
    /**
     * Running total of all expenses.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getTotalExpenses() {
        return null;
    }
    
    /**
     * Inserts a new expense into Room and optionally syncs to Firebase.
     * Runs on IO dispatcher (background thread) — safe to call from coroutine.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertExpense(@org.jetbrains.annotations.NotNull()
    com.expensetracker.model.ExpenseEntity expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Updates an existing expense.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateExpense(@org.jetbrains.annotations.NotNull()
    com.expensetracker.model.ExpenseEntity expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Deletes an expense from Room and Firebase.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteExpense(@org.jetbrains.annotations.NotNull()
    com.expensetracker.model.ExpenseEntity expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Returns LiveData for expenses filtered by category.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> getExpensesByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category) {
        return null;
    }
    
    /**
     * Returns LiveData for search results.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> searchExpenses(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    /**
     * Returns a list of CategorySummary objects for charts.
     * Calculates percentage share for each category.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCategorySummaries(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.expensetracker.model.CategorySummary>> $completion) {
        return null;
    }
    
    /**
     * Returns total expenses for the current month.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCurrentMonthTotal(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion) {
        return null;
    }
    
    /**
     * Returns total expenses for the previous month.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getPreviousMonthTotal(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion) {
        return null;
    }
    
    /**
     * Syncs an expense to Firebase Firestore under the current user's collection.
     * Fails silently if not authenticated or no internet.
     */
    private final void syncToFirebase(com.expensetracker.model.ExpenseEntity expense) {
    }
    
    /**
     * Deletes an expense from Firebase Firestore.
     */
    private final void deleteFromFirebase(java.lang.String firebaseId) {
    }
}