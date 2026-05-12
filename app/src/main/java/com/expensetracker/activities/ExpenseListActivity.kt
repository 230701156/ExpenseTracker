package com.expensetracker.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.expensetracker.R
import com.expensetracker.adapters.ExpenseAdapter
import com.expensetracker.databinding.ActivityExpenseListBinding
import com.expensetracker.model.ExpenseEntity
import com.expensetracker.viewmodel.ExpenseViewModel
import com.google.android.material.chip.Chip

/**
 * ExpenseListActivity shows ALL expenses with:
 * - Category filter chips
 * - Search bar
 * - Swipe-to-delete
 * - Tap to edit
 */
class ExpenseListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityExpenseListBinding
    private val viewModel: ExpenseViewModel by viewModels()
    private lateinit var expenseAdapter: ExpenseAdapter

    private var currentFilter = "All"
    private var allExpenses: List<ExpenseEntity> = emptyList()

    private val categories = listOf("All", "Food & Dining", "Travel & Transport",
        "Shopping", "Bills & Utilities", "Entertainment",
        "Health & Medical", "Education", "Others")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityExpenseListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupFilterChips()
        setupSearch()
        setupObservers()
        setupFab()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)
    }

    private fun setupRecyclerView() {
        expenseAdapter = ExpenseAdapter(
            onDeleteClick = { expense -> confirmDelete(expense) },
            onItemClick = { expense -> openEditExpense(expense) }
        )

        binding.rvExpenses.apply {
            adapter = expenseAdapter
            layoutManager = LinearLayoutManager(this@ExpenseListActivity)
        }

        // Swipe-to-delete gesture
        val swipeCallback = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            override fun onMove(rv: RecyclerView, vh: RecyclerView.ViewHolder,
                                target: RecyclerView.ViewHolder) = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val expense = expenseAdapter.currentList[position]
                confirmDelete(expense)
                // Reset the swipe (dialog will handle actual deletion)
                expenseAdapter.notifyItemChanged(position)
            }
        }
        ItemTouchHelper(swipeCallback).attachToRecyclerView(binding.rvExpenses)
    }

    private fun setupFilterChips() {
        categories.forEach { category ->
            val chip = Chip(this).apply {
                text = category
                isCheckable = true
                isChecked = category == "All"
                setChipBackgroundColorResource(R.color.chip_background_selector)
                setTextColor(resources.getColorStateList(R.color.chip_text_selector, theme))
            }
            chip.setOnClickListener {
                currentFilter = category
                applyFilter(category)
                // Uncheck all other chips
                for (i in 0 until binding.chipGroupFilter.childCount) {
                    val c = binding.chipGroupFilter.getChildAt(i) as? Chip
                    c?.isChecked = c?.text == category
                }
            }
            binding.chipGroupFilter.addView(chip)
        }
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false
            override fun onQueryTextChange(newText: String?): Boolean {
                filterExpenses(newText ?: "")
                return true
            }
        })
    }

    private fun setupObservers() {
        viewModel.allExpenses.observe(this) { expenses ->
            allExpenses = expenses ?: emptyList()
            applyFilter(currentFilter)
            updateSummary(allExpenses)
        }

        viewModel.operationResult.observe(this) { message ->
            if (!message.isNullOrEmpty()) {
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupFab() {
        binding.fabAddExpense.setOnClickListener {
            startActivity(Intent(this, AddExpenseActivity::class.java))
        }
    }

    // ─── Filtering ────────────────────────────────────────────────────────────

    private fun applyFilter(category: String) {
        val filtered = if (category == "All") allExpenses
        else allExpenses.filter { it.category == category }
        updateList(filtered)
    }

    private fun filterExpenses(query: String) {
        val filtered = allExpenses.filter { expense ->
            val matchesCategory = currentFilter == "All" || expense.category == currentFilter
            val matchesSearch = query.isEmpty() ||
                    expense.description.contains(query, ignoreCase = true) ||
                    expense.category.contains(query, ignoreCase = true) ||
                    expense.amount.toString().contains(query)
            matchesCategory && matchesSearch
        }
        updateList(filtered)
    }

    private fun updateList(expenses: List<ExpenseEntity>) {
        expenseAdapter.submitList(expenses)
        binding.tvEmptyState.visibility = if (expenses.isEmpty()) View.VISIBLE else View.GONE
        binding.tvResultCount.text = "${expenses.size} expense${if (expenses.size != 1) "s" else ""}"
    }

    private fun updateSummary(expenses: List<ExpenseEntity>) {
        val total = expenses.sumOf { it.amount }
        binding.tvFilterTotal.text = formatCurrency(total)
    }

    // ─── Delete Confirmation ──────────────────────────────────────────────────

    private fun confirmDelete(expense: ExpenseEntity) {
        AlertDialog.Builder(this)
            .setTitle("Delete Expense")
            .setMessage("Delete '${expense.description}' for ${formatCurrency(expense.amount)}?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteExpense(expense)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // ─── Navigation ───────────────────────────────────────────────────────────

    private fun openEditExpense(expense: ExpenseEntity) {
        val intent = Intent(this, AddExpenseActivity::class.java).apply {
            putExtra("expense_id", expense.id)
            putExtra("expense_amount", expense.amount)
            putExtra("expense_category", expense.category)
            putExtra("expense_date", expense.date)
            putExtra("expense_description", expense.description)
        }
        startActivity(intent)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    private fun formatCurrency(amount: Double): String {
        val format = java.text.NumberFormat.getCurrencyInstance(java.util.Locale("en", "IN"))
        return format.format(amount)
    }
}
