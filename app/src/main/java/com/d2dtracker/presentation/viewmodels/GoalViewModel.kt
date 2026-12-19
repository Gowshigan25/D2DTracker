package com.d2dtracker.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.d2dtracker.data.database.entities.Goal
import com.d2dtracker.data.database.entities.GoalProgress
import com.d2dtracker.domain.repositories.GoalRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class GoalUiState(
    val activeGoals: List<Goal> = emptyList(),
    val selectedGoal: Goal? = null,
    val selectedGoalProgress: GoalProgress? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class GoalViewModel(private val repository: GoalRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(GoalUiState())
    val uiState: StateFlow<GoalUiState> = _uiState.asStateFlow()

    init {
        loadActiveGoals()
    }

    private fun loadActiveGoals() {
        viewModelScope.launch {
            repository.getActiveGoals().collect { goals ->
                _uiState.value = _uiState.value.copy(activeGoals = goals)
            }
        }
    }

    fun addGoal(goal: Goal) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)
                repository.addGoal(goal)
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message,
                    isLoading = false
                )
            }
        }
    }

    fun selectGoal(goal: Goal) {
        _uiState.value = _uiState.value.copy(selectedGoal = goal)
        viewModelScope.launch {
            val progress = repository.getLatestProgress(goal.id)
            _uiState.value = _uiState.value.copy(selectedGoalProgress = progress)
        }
    }

    fun updateProgress(goalId: Long, progressPercent: Int, notes: String = "") {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)
                repository.updateProgress(goalId, progressPercent, notes)
                val progress = repository.getLatestProgress(goalId)
                _uiState.value = _uiState.value.copy(
                    selectedGoalProgress = progress,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message,
                    isLoading = false
                )
            }
        }
    }
}
