package com.himantha.budgetbuddy.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Wallet
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.himantha.budgetbuddy.ui.theme.CategoryBills
import com.himantha.budgetbuddy.ui.theme.CategoryFood
import com.himantha.budgetbuddy.ui.theme.CategoryOther
import com.himantha.budgetbuddy.ui.theme.CategoryShopping
import com.himantha.budgetbuddy.ui.theme.CategoryTransport

enum class ExpenseCategory(
    val displayName: String,
    val icon: ImageVector,
    val color: Color
) {
    FOOD("Food & Dining", Icons.Rounded.Restaurant, CategoryFood),
    TRANSPORT("Transport", Icons.Rounded.DirectionsCar, CategoryTransport),
    SHOPPING("Shopping", Icons.Rounded.ShoppingBag, CategoryShopping),
    BILLS("Bills & Utilities", Icons.AutoMirrored.Rounded.ReceiptLong, CategoryBills),
    OTHER("Other", Icons.Rounded.Wallet, CategoryOther)
}

data class Expense(
    val id: Int,
    val title: String,
    val amount: Double,
    val category: ExpenseCategory,
    val date: String
)

// Temporary mock data so we can preview and test the Home UI
val sampleExpenses = listOf(
    Expense(1, "Morning Coffee", 4.75, ExpenseCategory.FOOD, "Today, 8:30 AM"),
    Expense(2, "Uber to Office", 18.50, ExpenseCategory.TRANSPORT, "Today, 9:15 AM"),
    Expense(3, "Grocery Run", 64.20, ExpenseCategory.SHOPPING, "Yesterday"),
    Expense(4, "Internet Bill", 49.99, ExpenseCategory.BILLS, "Dec 12"),
    Expense(5, "Lunch with Friends", 27.40, ExpenseCategory.FOOD, "Dec 11"),
    Expense(6, "Headphones", 89.00, ExpenseCategory.SHOPPING, "Dec 10")
)