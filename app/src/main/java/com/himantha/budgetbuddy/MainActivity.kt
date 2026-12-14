package com.himantha.budgetbuddy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.himantha.budgetbuddy.model.sampleExpenses
import com.himantha.budgetbuddy.ui.home.HomeScreen
import com.himantha.budgetbuddy.ui.theme.BudgetBuddyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BudgetBuddyTheme {
                HomeScreen(
                    expenses = sampleExpenses,
                    monthlyBudget = 1500.0,
                    onAddExpenseClick = {
                        // Next step: open an Add Expense sheet/screen
                    }
                )
            }
        }
    }
}