package com.expensetracker.database;

/**
 * ExpenseDao provides all database operations for expenses.
 * Room generates the implementation automatically at compile time.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\nH\'J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u00a7@\u00a2\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u0012H\'J\u001c\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\n2\u0006\u0010\u0016\u001a\u00020\u0012H\'J\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\nH\'J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u00a7@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0012H\u00a7@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\nH\'J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\n2\u0006\u0010\u001f\u001a\u00020\u0012H\'J\u0016\u0010 \u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u0006!"}, d2 = {"Lcom/expensetracker/database/ExpenseDao;", "", "deleteAllExpenses", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteExpense", "expense", "Lcom/expensetracker/model/ExpenseEntity;", "(Lcom/expensetracker/model/ExpenseEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllExpenses", "Landroidx/lifecycle/LiveData;", "", "getAllExpensesList", "getCategoryTotals", "Lcom/expensetracker/database/CategoryTotal;", "getCountByCategory", "", "category", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExpensesByCategory", "getExpensesByMonth", "monthYear", "getRecentExpenses", "getTotalByCategory", "", "getTotalByMonth", "getTotalExpenses", "insertExpense", "", "searchExpenses", "query", "updateExpense", "app_debug"})
@androidx.room.Dao()
public abstract interface ExpenseDao {
    
    /**
     * Inserts a new expense. If a conflict occurs, it replaces the old record.
     * Returns the new row ID.
     */
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertExpense(@org.jetbrains.annotations.NotNull()
    com.expensetracker.model.ExpenseEntity expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    /**
     * Updates an existing expense matched by its primary key (id).
     */
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateExpense(@org.jetbrains.annotations.NotNull()
    com.expensetracker.model.ExpenseEntity expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Deletes a specific expense by its entity object.
     */
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteExpense(@org.jetbrains.annotations.NotNull()
    com.expensetracker.model.ExpenseEntity expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Deletes ALL expenses from the table (use with caution).
     */
    @androidx.room.Query(value = "DELETE FROM expenses")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAllExpenses(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Returns all expenses ordered by timestamp descending (newest first).
     * LiveData automatically notifies observers when data changes.
     */
    @androidx.room.Query(value = "SELECT * FROM expenses ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> getAllExpenses();
    
    /**
     * Returns all expenses as a plain list (for one-time reads in coroutines).
     */
    @androidx.room.Query(value = "SELECT * FROM expenses ORDER BY timestamp DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllExpensesList(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.expensetracker.model.ExpenseEntity>> $completion);
    
    /**
     * Returns the 5 most recent expenses for the dashboard.
     */
    @androidx.room.Query(value = "SELECT * FROM expenses ORDER BY timestamp DESC LIMIT 5")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> getRecentExpenses();
    
    /**
     * Returns the sum of all expense amounts. Returns 0.0 if no expenses.
     */
    @androidx.room.Query(value = "SELECT COALESCE(SUM(amount), 0.0) FROM expenses")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.lang.Double> getTotalExpenses();
    
    /**
     * Returns total for a specific category.
     */
    @androidx.room.Query(value = "SELECT COALESCE(SUM(amount), 0.0) FROM expenses WHERE category = :category")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    /**
     * Returns all expenses filtered by a specific category.
     */
    @androidx.room.Query(value = "SELECT * FROM expenses WHERE category = :category ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> getExpensesByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category);
    
    /**
     * Returns expenses where the date string contains the given month/year.
     * Date format is "dd/MM/yyyy", so monthYear would be "/01/2024" for January 2024.
     */
    @androidx.room.Query(value = "SELECT * FROM expenses WHERE date LIKE \'%\' || :monthYear ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> getExpensesByMonth(@org.jetbrains.annotations.NotNull()
    java.lang.String monthYear);
    
    /**
     * Total amount for a specific month.
     */
    @androidx.room.Query(value = "SELECT COALESCE(SUM(amount), 0.0) FROM expenses WHERE date LIKE \'%\' || :monthYear")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalByMonth(@org.jetbrains.annotations.NotNull()
    java.lang.String monthYear, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    /**
     * Returns category names and their total amounts for pie chart.
     */
    @androidx.room.Query(value = "SELECT category, SUM(amount) as total FROM expenses GROUP BY category ORDER BY total DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCategoryTotals(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.expensetracker.database.CategoryTotal>> $completion);
    
    /**
     * Returns count of expenses per category.
     */
    @androidx.room.Query(value = "SELECT COUNT(*) FROM expenses WHERE category = :category")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCountByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    /**
     * Searches expenses by description (case-insensitive).
     */
    @androidx.room.Query(value = "SELECT * FROM expenses WHERE description LIKE \'%\' || :query || \'%\' ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> searchExpenses(@org.jetbrains.annotations.NotNull()
    java.lang.String query);
}