package com.expensetracker.activities;

/**
 * AddExpenseActivity handles both adding NEW expenses and EDITING existing ones.
 *
 * Workflow:
 * 1. Fill in amount, category, date, description
 * 2. Tap Save — validates and saves via ViewModel
 * 3. Returns to previous screen on success
 *
 * Edit mode: Pass expense data via Intent extras.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0013H\u0014J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\b\u0010\u001a\u001a\u00020\u0013H\u0002J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0002J\b\u0010\u001f\u001a\u00020\u0013H\u0002J\u0010\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0007H\u0002J \u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006&"}, d2 = {"Lcom/expensetracker/activities/AddExpenseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/expensetracker/databinding/ActivityAddExpenseBinding;", "categories", "", "", "editingExpenseId", "", "isEditMode", "", "viewModel", "Lcom/expensetracker/viewmodel/ExpenseViewModel;", "getViewModel", "()Lcom/expensetracker/viewmodel/ExpenseViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "checkEditMode", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onSupportNavigateUp", "saveExpense", "setupCategoryDropdown", "setupDatePicker", "setupObservers", "setupSaveButton", "setupToolbar", "showDatePicker", "showValidationError", "message", "updateDateField", "day", "month", "year", "app_debug"})
public final class AddExpenseActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.expensetracker.databinding.ActivityAddExpenseBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    private int editingExpenseId = -1;
    private boolean isEditMode = false;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> categories = null;
    
    public AddExpenseActivity() {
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
    
    private final void setupCategoryDropdown() {
    }
    
    private final void setupDatePicker() {
    }
    
    private final void showDatePicker() {
    }
    
    private final void updateDateField(int day, int month, int year) {
    }
    
    /**
     * Check if we're in edit mode — if expense data was passed via Intent.
     */
    private final void checkEditMode() {
    }
    
    private final void setupSaveButton() {
    }
    
    private final void setupObservers() {
    }
    
    private final void saveExpense() {
    }
    
    private final void showValidationError(java.lang.String message) {
    }
    
    @java.lang.Override()
    protected void onStart() {
    }
    
    @java.lang.Override()
    public boolean onSupportNavigateUp() {
        return false;
    }
}