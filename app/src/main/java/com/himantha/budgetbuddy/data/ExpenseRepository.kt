package com.himantha.budgetbuddy.data

import com.himantha.budgetbuddy.data.local.ExpenseDao
import com.himantha.budgetbuddy.data.local.ExpenseEntity
import com.himantha.budgetbuddy.model.Expense
import com.himantha.budgetbuddy.model.ExpenseCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ExpenseRepository(
    private val expenseDao: ExpenseDao
) {
    val allExpenses: Flow<List<Expense>> =
        expenseDao.getAllExpenses().map { entities ->
            entities.map { it.toExpense() }
        }

    suspend fun addExpense(title: String, amount: Double, category:
    ExpenseCategory) {
        val entity = ExpenseEntity(
            title = title.trim(),
            amount = amount,
            category = category
        )
        expenseDao.insertExpense(entity)
    }

    suspend fun deleteExpense(id: Int) {
        expenseDao.deleteExpenseById(id)
    }

    suspend fun updateExpense(
        id: Int,
        title: String,
        amount: Double,
        category: ExpenseCategory
    ) {
        expenseDao.updateExpense(id, title, amount, category)
    }
}