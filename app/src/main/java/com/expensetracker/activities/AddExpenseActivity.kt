package com.expensetracker.activities

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.expensetracker.R
import com.expensetracker.databinding.ActivityAddExpenseBinding
import com.expensetracker.model.ExpenseEntity
import com.expensetracker.viewmodel.ExpenseViewModel
import java.util.Calendar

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
class AddExpenseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddExpenseBinding
    private val viewModel: ExpenseViewModel by viewModels()

    // If editing an existing expense, this holds its ID
    private var editingExpenseId: Int = -1
    private var isEditMode = false

    // Expense categories
    private val categories = listOf(
        "Food & Dining",
        "Travel & Transport",
        "Shopping",
        "Bills & Utilities",
        "Entertainment",
        "Health & Medical",
        "Education",
        "Others"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddExpenseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCategoryDropdown()
        setupDatePicker()
        checkEditMode()
        setupSaveButton()
        setupObservers()
    }

    // ─── Setup ────────────────────────────────────────────────────────────────

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)
    }

    private fun setupCategoryDropdown() {
        // AutoCompleteTextView dropdown adapter
        val adapter = ArrayAdapter(this, R.layout.item_dropdown, categories)
        binding.actvCategory.setAdapter(adapter)
        binding.actvCategory.threshold = 0 // Show all on first click

        // Show dropdown on click
        binding.actvCategory.setOnClickListener {
            binding.actvCategory.showDropDown()
        }
    }

    private fun setupDatePicker() {
        // Set today's date as default
        val calendar = Calendar.getInstance()
        updateDateField(
            calendar.get(Calendar.DAY_OF_MONTH),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.YEAR)
        )

        // Open DatePickerDialog when user taps date field
        binding.etDate.setOnClickListener { showDatePicker() }
        binding.tilDate.setEndIconOnClickListener { showDatePicker() }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val datePicker = DatePickerDialog(
            this,
            R.style.DatePickerDialogTheme,
            { _, year, month, day ->
                updateDateField(day, month, year)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        // Don't allow future dates
        datePicker.datePicker.maxDate = System.currentTimeMillis()
        datePicker.show()
    }

    private fun updateDateField(day: Int, month: Int, year: Int) {
        val formattedDate = String.format("%02d/%02d/%04d", day, month + 1, year)
        binding.etDate.setText(formattedDate)
    }

    /** Check if we're in edit mode — if expense data was passed via Intent. */
    private fun checkEditMode() {
        editingExpenseId = intent.getIntExtra("expense_id", -1)

        if (editingExpenseId != -1) {
            isEditMode = true
            binding.tvScreenTitle.text = "Edit Expense"
            binding.btnSave.text = "Update Expense"

            // Pre-fill fields with existing data
            binding.etAmount.setText(intent.getDoubleExtra("expense_amount", 0.0).toString())
            binding.actvCategory.setText(intent.getStringExtra("expense_category") ?: "")
            binding.etDate.setText(intent.getStringExtra("expense_date") ?: "")
            binding.etDescription.setText(intent.getStringExtra("expense_description") ?: "")
        } else {
            binding.tvScreenTitle.text = "Add Expense"
        }
    }

    private fun setupSaveButton() {
        binding.btnSave.setOnClickListener {
            saveExpense()
        }
    }

    private fun setupObservers() {
        viewModel.operationResult.observe(this) { message ->
            if (!message.isNullOrEmpty()) {
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                if (message.contains("successfully")) {
                    finish() // Return to previous screen on success
                }
            }
        }
    }

    // ─── Save Logic ───────────────────────────────────────────────────────────

    private fun saveExpense() {
        val amountStr = binding.etAmount.text.toString().trim()
        val category = binding.actvCategory.text.toString().trim()
        val date = binding.etDate.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()

        // Validate using ViewModel
        val error = viewModel.validateExpense(amountStr, category, date, description)
        if (error != null) {
            showValidationError(error)
            return
        }

        val expense = ExpenseEntity(
            id = if (isEditMode) editingExpenseId else 0,
            amount = amountStr.toDouble(),
            category = category,
            date = date,
            description = description,
            timestamp = System.currentTimeMillis()
        )

        if (isEditMode) {
            viewModel.updateExpense(expense)
        } else {
            viewModel.insertExpense(expense)
        }
    }

    private fun showValidationError(message: String) {
        // Show error on the relevant field
        when {
            message.contains("Amount") -> {
                binding.tilAmount.error = message
                binding.etAmount.requestFocus()
            }
            message.contains("category") -> {
                binding.tilCategory.error = message
            }
            message.contains("date") -> {
                binding.tilDate.error = message
            }
            message.contains("Description") -> {
                binding.tilDescription.error = message
                binding.etDescription.requestFocus()
            }
            else -> Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }

    // Clear errors when user starts typing
    override fun onStart() {
        super.onStart()
        binding.etAmount.setOnFocusChangeListener { _, _ -> binding.tilAmount.error = null }
        binding.etDescription.setOnFocusChangeListener { _, _ -> binding.tilDescription.error = null }
        binding.actvCategory.setOnItemClickListener { _, _, _, _ -> binding.tilCategory.error = null }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
