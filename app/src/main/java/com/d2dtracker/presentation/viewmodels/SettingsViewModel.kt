package com.d2dtracker.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.d2dtracker.data.database.AppDatabase
import com.d2dtracker.data.database.daos.ExpenseCategoryDao
import com.d2dtracker.data.database.entities.ExpenseCategory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class ResetState { IDLE, IN_PROGRESS, SUCCESS, WRONG_PASSWORD }

/**
 * Backs the Settings screen: category management (used by the transaction
 * dropdowns) and the password-protected "hard reset" that wipes all app data.
 */
class SettingsViewModel(
    private val database: AppDatabase,
    private val categoryDao: ExpenseCategoryDao
) : ViewModel() {

    val categories: StateFlow<List<ExpenseCategory>> = categoryDao.getAllCategories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _resetState = MutableStateFlow(ResetState.IDLE)
    val resetState: StateFlow<ResetState> = _resetState

    fun addCategory(name: String, type: String, emoji: String = "📌") {
        if (name.isBlank()) return
        viewModelScope.launch {
            categoryDao.insertCategory(ExpenseCategory(name = name.trim(), type = type, emoji = emoji))
        }
    }

    fun updateCategory(category: ExpenseCategory) {
        viewModelScope.launch { categoryDao.updateCategory(category) }
    }

    fun deleteCategory(category: ExpenseCategory) {
        viewModelScope.launch { categoryDao.deleteCategory(category) }
    }

    /** Validates the reset password and wipes every table in the database if correct. */
    fun attemptReset(password: String) {
        if (password != RESET_PASSWORD) {
            _resetState.value = ResetState.WRONG_PASSWORD
            return
        }
        viewModelScope.launch {
            _resetState.value = ResetState.IN_PROGRESS
            withContext(Dispatchers.IO) {
                database.clearAllTables()
            }
            _resetState.value = ResetState.SUCCESS
        }
    }

    fun clearResetState() {
        _resetState.value = ResetState.IDLE
    }

    companion object {
        private const val RESET_PASSWORD = "1234"
    }
}
