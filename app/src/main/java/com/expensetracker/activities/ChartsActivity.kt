package com.expensetracker.activities

import android.graphics.Color
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.expensetracker.R
import com.expensetracker.databinding.ActivityChartsBinding
import com.expensetracker.model.CategorySummary
import com.expensetracker.viewmodel.ExpenseViewModel
import com.github.mikephil.charting.animation.Easing
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.formatter.PercentFormatter
import com.github.mikephil.charting.utils.ColorTemplate

/**
 * ChartsActivity displays beautiful analytics charts:
 *
 * 1. PIE CHART — Category breakdown (% of total per category)
 * 2. BAR CHART — Spending per category (absolute amounts)
 * 3. SUMMARY CARDS — Category-wise totals with icons
 */
class ChartsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChartsBinding
    private val viewModel: ExpenseViewModel by viewModels()

    // Rich color palette for charts
    private val chartColors = listOf(
        Color.parseColor("#FF6B6B"),  // Coral Red     — Food
        Color.parseColor("#4ECDC4"),  // Teal          — Travel
        Color.parseColor("#45B7D1"),  // Sky Blue      — Shopping
        Color.parseColor("#96CEB4"),  // Sage Green    — Bills
        Color.parseColor("#FFEAA7"),  // Yellow        — Entertainment
        Color.parseColor("#DDA0DD"),  // Plum          — Health
        Color.parseColor("#98D8C8"),  // Mint          — Education
        Color.parseColor("#F7DC6F")   // Gold          — Others
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChartsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupObservers()

        // Trigger data load
        viewModel.loadCategorySummaries()
        viewModel.loadMonthlyTotals()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)
    }

    private fun setupObservers() {
        viewModel.categorySummaries.observe(this) { summaries ->
            if (summaries.isNotEmpty()) {
                setupPieChart(summaries)
                setupBarChart(summaries)
                setupCategoryBreakdown(summaries)
                binding.layoutNoData.visibility = android.view.View.GONE
                binding.scrollContent.visibility = android.view.View.VISIBLE
            } else {
                binding.layoutNoData.visibility = android.view.View.VISIBLE
                binding.scrollContent.visibility = android.view.View.GONE
            }
        }

        viewModel.currentMonthTotal.observe(this) { current ->
            binding.tvCurrentMonthValue.text = formatCurrency(current ?: 0.0)
        }

        viewModel.previousMonthTotal.observe(this) { previous ->
            binding.tvPrevMonthValue.text = formatCurrency(previous ?: 0.0)
        }
    }

    // ─── Pie Chart ────────────────────────────────────────────────────────────

    private fun setupPieChart(summaries: List<CategorySummary>) {
        val entries = summaries.mapIndexed { index, summary ->
            PieEntry(summary.percentage, summary.category)
        }

        val dataSet = PieDataSet(entries, "").apply {
            colors = chartColors.take(summaries.size)
            valueTextColor = Color.WHITE
            valueTextSize = 11f
            valueFormatter = PercentFormatter(binding.pieChart)
            sliceSpace = 3f
            selectionShift = 8f
        }

        val pieData = PieData(dataSet)

        binding.pieChart.apply {
            data = pieData
            description.isEnabled = false
            isDrawHoleEnabled = true
            holeRadius = 55f
            transparentCircleRadius = 62f

            setHoleColor(Color.TRANSPARENT)   // ✅ FIXED

            setTransparentCircleColor(Color.WHITE)
            setTransparentCircleAlpha(30)
            setUsePercentValues(true)
            setDrawCenterText(true)
            centerText = "Expenses\nby Category"
            setCenterTextSize(13f)
            setCenterTextColor(Color.WHITE)
            legend.isEnabled = false
            setExtraOffsets(5f, 10f, 5f, 5f)
            animateY(1200, Easing.EaseInOutQuad)
            invalidate()
        }
    }

    // ─── Bar Chart ────────────────────────────────────────────────────────────

    private fun setupBarChart(summaries: List<CategorySummary>) {
        val entries = summaries.mapIndexed { index, summary ->
            BarEntry(index.toFloat(), summary.totalAmount.toFloat())
        }

        val dataSet = BarDataSet(entries, "Amount (₹)").apply {
            colors = chartColors.take(summaries.size)
            valueTextColor = Color.WHITE
            valueTextSize = 10f
            valueFormatter = object : com.github.mikephil.charting.formatter.ValueFormatter() {
                override fun getFormattedValue(value: Float): String {
                    return when {
                        value >= 1000 -> "₹${(value / 1000).toInt()}k"
                        else -> "₹${value.toInt()}"
                    }
                }
            }
        }

        val barData = BarData(dataSet).apply {
            barWidth = 0.6f
        }

        val labels = summaries.map { it.category.substringBefore(" & ").substringBefore(" & ") }

        binding.barChart.apply {
            data = barData
            description.isEnabled = false
            legend.isEnabled = false
            setFitBars(true)
            setDrawGridBackground(false)
            setDrawBorders(false)

            xAxis.apply {
                valueFormatter = IndexAxisValueFormatter(labels)
                position = XAxis.XAxisPosition.BOTTOM
                granularity = 1f
                isGranularityEnabled = true
                textColor = Color.WHITE
                textSize = 10f
                gridColor = Color.parseColor("#30FFFFFF")
                axisLineColor = Color.parseColor("#50FFFFFF")
                labelRotationAngle = -30f
            }

            axisLeft.apply {
                textColor = Color.WHITE
                gridColor = Color.parseColor("#30FFFFFF")
                axisLineColor = Color.TRANSPARENT
                textSize = 10f
            }

            axisRight.isEnabled = false
            animateY(1000, Easing.EaseInOutQuart)
            invalidate()
        }
    }

    // ─── Category Breakdown Cards ─────────────────────────────────────────────

    private fun setupCategoryBreakdown(summaries: List<CategorySummary>) {
        val inflater = layoutInflater
        binding.llCategoryBreakdown.removeAllViews()

        summaries.forEachIndexed { index, summary ->
            val view = inflater.inflate(R.layout.item_category_summary, binding.llCategoryBreakdown, false)

            val colorDot = view.findViewById<android.view.View>(R.id.viewColorDot)
            val tvCategory = view.findViewById<android.widget.TextView>(R.id.tvCategory)
            val tvAmount = view.findViewById<android.widget.TextView>(R.id.tvAmount)
            val tvPercent = view.findViewById<android.widget.TextView>(R.id.tvPercent)
            val progressBar = view.findViewById<android.widget.ProgressBar>(R.id.progressCategory)

            colorDot.setBackgroundColor(chartColors[index % chartColors.size])
            tvCategory.text = summary.category
            tvAmount.text = formatCurrency(summary.totalAmount)
            tvPercent.text = "${summary.percentage.toInt()}%"
            progressBar.progress = summary.percentage.toInt()
            progressBar.progressTintList = android.content.res.ColorStateList.valueOf(
                chartColors[index % chartColors.size]
            )

            binding.llCategoryBreakdown.addView(view)
        }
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
