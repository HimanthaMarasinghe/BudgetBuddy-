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
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.rememberCoroutineScope
import com.himantha.budgetbuddy.ui.components.AppDrawerContent
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val homeViewModel: HomeViewModel = viewModel()
            val uiState by homeViewModel.uiState.collectAsState()

            BudgetBuddyTheme(themeMode = uiState.themeMode) {
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        AppDrawerContent(
                            selectedThemeMode = uiState.themeMode,
                            onThemeModeSelected = { mode -> homeViewModel.setThemeMode(mode) },
                            onCloseDrawer = { scope.launch { drawerState.close()
                            } }
                        )
                    }
                ) {
                HomeScreen(
                        expenses = uiState.expenses,
                        monthlyBudget = uiState.monthlyBudget,
                        onMenuClick = {
                            scope.launch { drawerState.open() }
                        },
                        onAddExpenseClick = { homeViewModel.openAddBottomSheet() },
                        onDeleteExpenseClick = { id -> homeViewModel.deleteExpense(id) },
                        onEditExpenseClick = { expense -> homeViewModel.openEditBottomSheet(expense) }
                    )
                }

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