package com.expensetracker.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.expensetracker.databinding.ItemExpenseBinding
import com.expensetracker.model.ExpenseEntity
import java.text.NumberFormat
import java.util.Locale

/**
 * ExpenseAdapter is a RecyclerView adapter that displays a list of expenses.
 *
 * Extends ListAdapter (instead of plain RecyclerView.Adapter) for:
 * - Automatic DiffUtil (only re-renders changed items — better performance)
 * - Built-in submitList() method
 *
 * Supports:
 * - Delete button click
 * - Item tap (for editing)
 */
class ExpenseAdapter(
    private val onDeleteClick: (ExpenseEntity) -> Unit,
    private val onItemClick: (ExpenseEntity) -> Unit
) : ListAdapter<ExpenseEntity, ExpenseAdapter.ExpenseViewHolder>(DIFF_CALLBACK) {

    companion object {
        // DiffCallback tells RecyclerView how to identify and compare items
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<ExpenseEntity>() {

            /** Two items are the SAME item if they have the same ID */
            override fun areItemsTheSame(old: ExpenseEntity, new: ExpenseEntity): Boolean {
                return old.id == new.id
            }

            /** Two items have the SAME CONTENT if all fields match */
            override fun areContentsTheSame(old: ExpenseEntity, new: ExpenseEntity): Boolean {
                return old == new
            }
        }
    }

    // Category → Emoji icon mapping
    private val categoryIcons = mapOf(
        "Food & Dining"       to "🍽️",
        "Travel & Transport"  to "✈️",
        "Shopping"            to "🛍️",
        "Bills & Utilities"   to "💡",
        "Entertainment"       to "🎬",
        "Health & Medical"    to "🏥",
        "Education"           to "📚",
        "Others"              to "📦"
    )

    // Category → Color (for the accent stripe on each card)
    private val categoryColors = mapOf(
        "Food & Dining"       to "#FF6B6B",
        "Travel & Transport"  to "#4ECDC4",
        "Shopping"            to "#45B7D1",
        "Bills & Utilities"   to "#96CEB4",
        "Entertainment"       to "#F7DC6F",
        "Health & Medical"    to "#DDA0DD",
        "Education"           to "#98D8C8",
        "Others"              to "#F0A07A"
    )

    // ─── ViewHolder ───────────────────────────────────────────────────────────

    inner class ExpenseViewHolder(private val binding: ItemExpenseBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(expense: ExpenseEntity) {
            // Emoji icon for category
            binding.tvCategoryIcon.text = categoryIcons[expense.category] ?: "💰"

            // Category name
            binding.tvCategory.text = expense.category

            // Description
            binding.tvDescription.text = expense.description

            // Date
            binding.tvDate.text = expense.date

            // Amount — formatted as Indian Rupee
            binding.tvAmount.text = formatCurrency(expense.amount)

            // Accent color stripe based on category
            val colorHex = categoryColors[expense.category] ?: "#6C63FF"
            binding.viewAccent.setBackgroundColor(android.graphics.Color.parseColor(colorHex))

            // Delete button
            binding.btnDelete.setOnClickListener {
                onDeleteClick(expense)
            }

            // Item tap — for editing
            binding.root.setOnClickListener {
                onItemClick(expense)
            }
        }
    }

    // ─── Adapter Overrides ────────────────────────────────────────────────────

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val binding = ItemExpenseBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ExpenseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    // ─── Helpers ─────────────────────────────────────────────────────────────

    private fun formatCurrency(amount: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
        return format.format(amount)
    }
}
