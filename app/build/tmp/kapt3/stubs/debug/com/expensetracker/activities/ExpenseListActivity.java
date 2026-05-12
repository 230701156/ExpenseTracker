package com.expensetracker.activities;

/**
 * ExpenseListActivity shows ALL expenses with:
 * - Category filter chips
 * - Search bar
 * - Swipe-to-delete
 * - Tap to edit
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0002J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\b\u0010#\u001a\u00020\u0014H\u0002J\b\u0010$\u001a\u00020\u0014H\u0002J\b\u0010%\u001a\u00020\u0014H\u0002J\b\u0010&\u001a\u00020\u0014H\u0002J\b\u0010\'\u001a\u00020\u0014H\u0002J\b\u0010(\u001a\u00020\u0014H\u0002J\u0016\u0010)\u001a\u00020\u00142\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0016\u0010+\u001a\u00020\u00142\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006,"}, d2 = {"Lcom/expensetracker/activities/ExpenseListActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "allExpenses", "", "Lcom/expensetracker/model/ExpenseEntity;", "binding", "Lcom/expensetracker/databinding/ActivityExpenseListBinding;", "categories", "", "currentFilter", "expenseAdapter", "Lcom/expensetracker/adapters/ExpenseAdapter;", "viewModel", "Lcom/expensetracker/viewmodel/ExpenseViewModel;", "getViewModel", "()Lcom/expensetracker/viewmodel/ExpenseViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "applyFilter", "", "category", "confirmDelete", "expense", "filterExpenses", "query", "formatCurrency", "amount", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSupportNavigateUp", "", "openEditExpense", "setupFab", "setupFilterChips", "setupObservers", "setupRecyclerView", "setupSearch", "setupToolbar", "updateList", "expenses", "updateSummary", "app_debug"})
public final class ExpenseListActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.expensetracker.databinding.ActivityExpenseListBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    private com.expensetracker.adapters.ExpenseAdapter expenseAdapter;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String currentFilter = "All";
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.expensetracker.model.ExpenseEntity> allExpenses;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> categories = null;
    
    public ExpenseListActivity() {
        super();
    }
    
    private final com.expensetracker.viewmodel.ExpenseViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupToolbar() {
    }
    
    private final void setupRecyclerView() {
    }
    
    private final void setupFilterChips() {
    }
    
    private final void setupSearch() {
    }
    
    private final void setupObservers() {
    }
    
    private final void setupFab() {
    }
    
    private final void applyFilter(java.lang.String category) {
    }
    
    private final void filterExpenses(java.lang.String query) {
    }
    
    private final void updateList(java.util.List<com.expensetracker.model.ExpenseEntity> expenses) {
    }
    
    private final void updateSummary(java.util.List<com.expensetracker.model.ExpenseEntity> expenses) {
    }
    
    private final void confirmDelete(com.expensetracker.model.ExpenseEntity expense) {
    }
    
    private final void openEditExpense(com.expensetracker.model.ExpenseEntity expense) {
    }
    
    @java.lang.Override()
    public boolean onSupportNavigateUp() {
        return false;
    }
    
    private final java.lang.String formatCurrency(double amount) {
        return null;
    }
}