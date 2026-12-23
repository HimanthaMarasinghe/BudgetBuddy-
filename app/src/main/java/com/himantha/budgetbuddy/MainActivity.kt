package com.himantha.budgetbuddy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.himantha.budgetbuddy.ui.home.HomeScreen
import com.himantha.budgetbuddy.ui.theme.BudgetBuddyTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.himantha.budgetbuddy.ui.home.AddExpenseBottomSheet
import com.himantha.budgetbuddy.ui.home.HomeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BudgetBuddyTheme {
                val homeViewModel: HomeViewModel = viewModel()
                val uiState by homeViewModel.uiState.collectAsState()

                HomeScreen(
                    expenses = uiState.expenses,
                    monthlyBudget = uiState.monthlyBudget,
                    onAddExpenseClick = { homeViewModel.openAddBottomSheet() },
                    onDeleteExpenseClick = { id -> homeViewModel.deleteExpense(id) },
                    onEditExpenseClick = { expense -> homeViewModel.openEditBottomSheet(expense) }
                )

                if (uiState.isAddBottomSheetOpen) {
                    val editingExpense = uiState.editingExpense
                    AddExpenseBottomSheet(
                        initialExpense = editingExpense,
                        onDismiss = { homeViewModel.closeAddBottomSheet() },
                        onConfirm = {
                            title, amount, category ->
                            if (editingExpense != null) {
                                homeViewModel.updateExpense(
                                    editingExpense.id,
                                    title,
                                    amount,
                                    category
                                )
                            } else
                                homeViewModel.addExpense(title, amount, category)
                        }
                    )
                }
            }
        }
    }
}