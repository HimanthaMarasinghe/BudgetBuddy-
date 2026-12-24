package com.himantha.budgetbuddy.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.himantha.budgetbuddy.data.ExpenseRepository
import com.himantha.budgetbuddy.data.local.BudgetBuddyDatabase
import com.himantha.budgetbuddy.model.Expense
import com.himantha.budgetbuddy.model.ExpenseCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.himantha.budgetbuddy.data.UserPreferencesRepository
import com.himantha.budgetbuddy.ui.theme.AppThemeMode

data class HomeUiState(
    val expenses: List<Expense> = emptyList(),
    val monthlyBudget: Double = 1500.0,
    val isAddBottomSheetOpen: Boolean = false,
    val editingExpense: Expense? = null,
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM
)

class HomeViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository: ExpenseRepository
    private val userPreferences: UserPreferencesRepository
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        val dao =
            BudgetBuddyDatabase.getDatabase(application).expenseDao()
        repository = ExpenseRepository(dao)
        userPreferences = UserPreferencesRepository(application)

        // Listen to live updates from the SQLite database
        viewModelScope.launch {
            repository.allExpenses.collect { expensesFromDb ->
                _uiState.update { currentState ->
                    currentState.copy(expenses = expensesFromDb)
                }
            }
        }

        // Listen to saved theme preference from DataStore
        viewModelScope.launch {
            userPreferences.themeMode.collect { savedTheme ->
                _uiState.update { currentState ->
                    currentState.copy(themeMode = savedTheme)
                }
            }
        }
    }

    fun addExpense(title: String, amount: Double, category:
    ExpenseCategory) {
        viewModelScope.launch {
            repository.addExpense(title, amount, category)
            _uiState.update { it.copy(isAddBottomSheetOpen = false) }
        }
    }

    fun deleteExpense(id: Int) {
        viewModelScope.launch {
            repository.deleteExpense(id)
        }
    }

    fun updateExpense(id: Int, title: String, amount: Double, category:
    ExpenseCategory) {
        viewModelScope.launch {
            repository.updateExpense(id, title, amount, category)
            _uiState.update {
                it.copy(
                    isAddBottomSheetOpen = false,
                    editingExpense = null
                )
            }
        }
    }

    fun openAddBottomSheet() {
        _uiState.update {
            it.copy(
                isAddBottomSheetOpen = true,
                editingExpense = null
            )
        }
    }

    fun openEditBottomSheet(expense: Expense) {
        _uiState.update {
            it.copy(
                isAddBottomSheetOpen = true,
                editingExpense = expense
            )
        }
    }

    fun closeAddBottomSheet() {
        _uiState.update {
            it.copy(
                isAddBottomSheetOpen = false,
                editingExpense = null
            )
        }
    }

    fun setThemeMode(mode: AppThemeMode) {
        viewModelScope.launch {
            userPreferences.setThemeMode(mode)
        }
    }
}