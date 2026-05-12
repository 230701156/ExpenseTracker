package com.expensetracker.activities

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.expensetracker.R
import com.expensetracker.adapters.ExpenseAdapter
import com.expensetracker.databinding.ActivityMainBinding
import com.expensetracker.model.ExpenseEntity
import com.expensetracker.viewmodel.ExpenseViewModel
import com.google.firebase.auth.FirebaseAuth
import java.text.NumberFormat
import java.util.Locale

/**
 * MainActivity is the Dashboard — the first screen after login.
 *
 * Shows:
 * - Total expenses summary card
 * - Month comparison (this month vs last month)
 * - Recent 5 transactions
 * - FAB to add new expense
 * - Navigation to full list and charts
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ExpenseViewModel by viewModels()
    private lateinit var recentAdapter: ExpenseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupObservers()
        setupClickListeners()

        // Load monthly comparison data
        viewModel.loadMonthlyTotals()
    }

    // ─── Setup ────────────────────────────────────────────────────────────────

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Show user email or "Guest"
        val user = FirebaseAuth.getInstance().currentUser
        val displayName = when {
            user == null -> "Guest"
            user.isAnonymous -> "Guest"
            user.email != null -> user.email!!.substringBefore("@")
            else -> "User"
        }
        binding.tvGreeting.text = "Hello, $displayName 👋"
    }

    private fun setupRecyclerView() {
        recentAdapter = ExpenseAdapter(
            onDeleteClick = { expense -> viewModel.deleteExpense(expense) },
            onItemClick = { expense -> openEditExpense(expense) }
        )
        binding.rvRecentExpenses.apply {
            adapter = recentAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
            isNestedScrollingEnabled = false
        }
    }

    private fun setupObservers() {
        // Observe total expenses — update the header card
        viewModel.totalExpenses.observe(this) { total ->
            binding.tvTotalAmount.text = formatCurrency(total ?: 0.0)
        }

        // Observe recent 5 expenses for the dashboard list
        viewModel.recentExpenses.observe(this) { expenses ->
            recentAdapter.submitList(expenses)
            binding.tvNoTransactions.visibility =
                if (expenses.isNullOrEmpty()) View.VISIBLE else View.GONE
        }

        // Observe monthly totals for comparison
        viewModel.currentMonthTotal.observe(this) { current ->
            binding.tvCurrentMonthAmount.text = formatCurrency(current ?: 0.0)
        }

        viewModel.previousMonthTotal.observe(this) { previous ->
            binding.tvPrevMonthAmount.text = formatCurrency(previous ?: 0.0)
        }

        // Show toast messages from ViewModel operations
        viewModel.operationResult.observe(this) { message ->
            if (!message.isNullOrEmpty()) {
                android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupClickListeners() {
        // FAB — Add new expense
        binding.fabAddExpense.setOnClickListener {
            startActivity(Intent(this, AddExpenseActivity::class.java))
        }

        // "See All" button — go to full expense list
        binding.btnSeeAll.setOnClickListener {
            startActivity(Intent(this, ExpenseListActivity::class.java))
        }

        // Charts button
        binding.btnViewCharts.setOnClickListener {
            startActivity(Intent(this, ChartsActivity::class.java))
        }

        // Total card click — also goes to full list
        binding.cardTotalExpenses.setOnClickListener {
            startActivity(Intent(this, ExpenseListActivity::class.java))
        }
    }

    // ─── Menu ─────────────────────────────────────────────────────────────────

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_charts -> {
                startActivity(Intent(this, ChartsActivity::class.java))
                true
            }
            R.id.action_logout -> {
                FirebaseAuth.getInstance().signOut()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // ─── Resume Refresh ───────────────────────────────────────────────────────

    override fun onResume() {
        super.onResume()
        // Refresh monthly totals when returning to dashboard
        viewModel.loadMonthlyTotals()
    }

    // ─── Helpers ─────────────────────────────────────────────────────────────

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

    /** Formats a Double as Indian Rupee currency (₹1,234.56) */
    private fun formatCurrency(amount: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
        return format.format(amount)
    }
}
