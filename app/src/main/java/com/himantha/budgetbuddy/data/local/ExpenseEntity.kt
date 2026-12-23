package com.himantha.budgetbuddy.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.himantha.budgetbuddy.model.Expense
import com.himantha.budgetbuddy.model.ExpenseCategory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val amount: Double,
    val category: ExpenseCategory,
    val createdAtMillis: Long = System.currentTimeMillis()
) {
    fun toExpense(): Expense {
        val formatter = SimpleDateFormat("MMM d, h:mm a",
            Locale.getDefault())
        return Expense(
            id = id,
            title = title,
            amount = amount,
            category = category,
            date = formatter.format(Date(createdAtMillis))
        )
    }
}