package com.d2dtracker.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.d2dtracker.data.database.entities.Account
import com.d2dtracker.data.database.entities.ExpenseCategory
import com.d2dtracker.data.database.entities.Transaction
import com.d2dtracker.domain.repositories.FinanceRepository
import com.d2dtracker.utils.DateUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FinanceUiState(
    val accounts: List<Account> = emptyList(),
    val transactions: List<Transaction> = emptyList(),
    val totalBalance: Double = 0.0,
    val monthlyIncome: Double = 0.0,
    val monthlyExpense: Double = 0.0,
    val currentMonthExpenses: List<Transaction> = emptyList(),
    val categories: List<ExpenseCategory> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class FinanceViewModel(private val repository: FinanceRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(FinanceUiState())
    val uiState: StateFlow<FinanceUiState> = _uiState.asStateFlow()

    init {
        loadAccounts()
        loadTotalBalance()
        loadRecentTransactions()
        loadMonthlyTotals()
        loadCurrentMonthExpenses()
        loadCategories()
    }

    private fun loadAccounts() {
        viewModelScope.launch {
            repository.getAllAccounts().collect { accounts ->
                _uiState.value = _uiState.value.copy(accounts = accounts)
            }
        }
    }

    private fun loadTotalBalance() {
        viewModelScope.launch {
            repository.getTotalBalance().collect { balance ->
                _uiState.value = _uiState.value.copy(totalBalance = balance ?: 0.0)
            }
        }
    }

    private fun loadRecentTransactions() {
        viewModelScope.launch {
            repository.getRecentTransactions().collect { transactions ->
                _uiState.value = _uiState.value.copy(transactions = transactions)
            }
        }
    }

    private fun loadMonthlyTotals() {
        val start = DateUtils.getMonthStartMs()
        val end = DateUtils.getMonthEndMs()
        viewModelScope.launch {
            repository.getMonthlyIncomeFlow(start, end).collect { income ->
                _uiState.value = _uiState.value.copy(monthlyIncome = income ?: 0.0)
            }
        }
        viewModelScope.launch {
            repository.getMonthlyExpenseFlow(start, end).collect { expense ->
                _uiState.value = _uiState.value.copy(monthlyExpense = expense ?: 0.0)
            }
        }
    }

    /** Current month's individual expense transactions — powers the pie chart & calendar view. */
    private fun loadCurrentMonthExpenses() {
        val start = DateUtils.getMonthStartMs()
        val end = DateUtils.getMonthEndMs()
        viewModelScope.launch {
            repository.getTransactionsByType("EXPENSE", start, end).collect { expenses ->
                _uiState.value = _uiState.value.copy(currentMonthExpenses = expenses)
            }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            repository.getActiveCategories().collect { categories ->
                _uiState.value = _uiState.value.copy(categories = categories)
            }
        }
    }

    fun addAccount(account: Account) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)
                repository.addAccount(account)
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message,
                    isLoading = false
                )
            }
        }
    }

    fun updateAccount(account: Account) {
        viewModelScope.launch {
            try {
                repository.updateAccount(account)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun deleteAccount(account: Account) {
        viewModelScope.launch {
            try {
                repository.deleteAccount(account)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun addTransaction(transaction: Transaction) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)
                repository.addTransaction(transaction)
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message,
                    isLoading = false
                )
            }
        }
    }
}
