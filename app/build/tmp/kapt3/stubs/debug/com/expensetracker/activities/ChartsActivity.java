package com.expensetracker.activities;

/**
 * ChartsActivity displays beautiful analytics charts:
 *
 * 1. PIE CHART — Category breakdown (% of total per category)
 * 2. BAR CHART — Spending per category (absolute amounts)
 * 3. SUMMARY CARDS — Category-wise totals with icons
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0016\u0010\u0018\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0006H\u0002J\u0016\u0010\u001b\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0006H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\u0016\u0010\u001d\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0006H\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001f"}, d2 = {"Lcom/expensetracker/activities/ChartsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/expensetracker/databinding/ActivityChartsBinding;", "chartColors", "", "", "viewModel", "Lcom/expensetracker/viewmodel/ExpenseViewModel;", "getViewModel", "()Lcom/expensetracker/viewmodel/ExpenseViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "formatCurrency", "", "amount", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onSupportNavigateUp", "", "setupBarChart", "summaries", "Lcom/expensetracker/model/CategorySummary;", "setupCategoryBreakdown", "setupObservers", "setupPieChart", "setupToolbar", "app_debug"})
public final class ChartsActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.expensetracker.databinding.ActivityChartsBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Integer> chartColors = null;
    
    public ChartsActivity() {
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
    
    private final void setupObservers() {
    }
    
    private final void setupPieChart(java.util.List<com.expensetracker.model.CategorySummary> summaries) {
    }
    
    private final void setupBarChart(java.util.List<com.expensetracker.model.CategorySummary> summaries) {
    }
    
    private final void setupCategoryBreakdown(java.util.List<com.expensetracker.model.CategorySummary> summaries) {
    }
    
    @java.lang.Override()
    public boolean onSupportNavigateUp() {
        return false;
    }
    
    private final java.lang.String formatCurrency(double amount) {
        return null;
    }
}