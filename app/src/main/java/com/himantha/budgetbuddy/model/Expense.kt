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