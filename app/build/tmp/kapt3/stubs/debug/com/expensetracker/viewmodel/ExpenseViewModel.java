package com.expensetracker.viewmodel;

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
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\fJ\u000e\u0010\'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u000eJ\u000e\u0010)\u001a\u00020%2\u0006\u0010&\u001a\u00020\fJ\u0006\u0010*\u001a\u00020%J\u0006\u0010+\u001a\u00020%J\u000e\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020\u000eJ\u000e\u0010.\u001a\u00020%2\u0006\u0010&\u001a\u00020\fJ(\u0010/\u001a\u0004\u0018\u00010\u000e2\u0006\u00100\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u000eR\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0013\u00a8\u00063"}, d2 = {"Lcom/expensetracker/viewmodel/ExpenseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_categorySummaries", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/expensetracker/model/CategorySummary;", "_currentMonthTotal", "", "_filteredExpenses", "Lcom/expensetracker/model/ExpenseEntity;", "_operationResult", "", "_previousMonthTotal", "allExpenses", "Landroidx/lifecycle/LiveData;", "getAllExpenses", "()Landroidx/lifecycle/LiveData;", "categorySummaries", "getCategorySummaries", "currentMonthTotal", "getCurrentMonthTotal", "filteredExpenses", "getFilteredExpenses", "operationResult", "getOperationResult", "previousMonthTotal", "getPreviousMonthTotal", "recentExpenses", "getRecentExpenses", "repository", "Lcom/expensetracker/repository/ExpenseRepository;", "totalExpenses", "getTotalExpenses", "deleteExpense", "", "expense", "filterByCategory", "category", "insertExpense", "loadCategorySummaries", "loadMonthlyTotals", "searchExpenses", "query", "updateExpense", "validateExpense", "amountStr", "date", "description", "app_debug"})
public final class ExpenseViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.expensetracker.repository.ExpenseRepository repository = null;
    
    /**
     * All expenses — observe in ExpenseListActivity
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> allExpenses = null;
    
    /**
     * Recent 5 expenses — observe in MainActivity dashboard
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> recentExpenses = null;
    
    /**
     * Grand total of all expenses
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Double> totalExpenses = null;
    
    /**
     * LiveData for filtered expenses (by category or search)
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> _filteredExpenses = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> filteredExpenses = null;
    
    /**
     * Category summaries for charts
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.expensetracker.model.CategorySummary>> _categorySummaries = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.CategorySummary>> categorySummaries = null;
    
    /**
     * Current month total
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Double> _currentMonthTotal = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Double> currentMonthTotal = null;
    
    /**
     * Previous month total
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Double> _previousMonthTotal = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Double> previousMonthTotal = null;
    
    /**
     * Operation result messages for UI toasts
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _operationResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> operationResult = null;
    
    public ExpenseViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    /**
     * All expenses — observe in ExpenseListActivity
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> getAllExpenses() {
        return null;
    }
    
    /**
     * Recent 5 expenses — observe in MainActivity dashboard
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> getRecentExpenses() {
        return null;
    }
    
    /**
     * Grand total of all expenses
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getTotalExpenses() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.ExpenseEntity>> getFilteredExpenses() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.expensetracker.model.CategorySummary>> getCategorySummaries() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getCurrentMonthTotal() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getPreviousMonthTotal() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getOperationResult() {
        return null;
    }
    
    /**
     * Inserts a new expense.
     * Validates the expense before saving.
     */
    public final void insertExpense(@org.jetbrains.annotations.NotNull()
    com.expensetracker.model.ExpenseEntity expense) {
    }
    
    /**
     * Updates an existing expense.
     */
    public final void updateExpense(@org.jetbrains.annotations.NotNull()
    com.expensetracker.model.ExpenseEntity expense) {
    }
    
    /**
     * Deletes an expense.
     */
    public final void deleteExpense(@org.jetbrains.annotations.NotNull()
    com.expensetracker.model.ExpenseEntity expense) {
    }
    
    /**
     * Filters expenses by category.
     * Pass "All" to reset the filter.
     */
    public final void filterByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category) {
    }
    
    /**
     * Searches expenses by description text.
     */
    public final void searchExpenses(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
    
    /**
     * Loads category summaries for the pie chart.
     * Call this when opening the Charts screen.
     */
    public final void loadCategorySummaries() {
    }
    
    /**
     * Loads monthly totals for comparison widget.
     */
    public final void loadMonthlyTotals() {
    }
    
    /**
     * Validates expense input fields.
     * Returns null if valid, or an error message string if invalid.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String validateExpense(@org.jetbrains.annotations.NotNull()
    java.lang.String amountStr, @org.jetbrains.annotations.NotNull()
    java.lang.String category, @org.jetbrains.annotations.NotNull()
    java.lang.String date, @org.jetbrains.annotations.NotNull()
    java.lang.String description) {
        return null;
    }
}