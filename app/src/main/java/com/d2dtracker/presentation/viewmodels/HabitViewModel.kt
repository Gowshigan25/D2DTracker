package com.d2dtracker.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.d2dtracker.data.database.entities.Habit
import com.d2dtracker.data.database.entities.HabitCompletion
import com.d2dtracker.domain.repositories.HabitRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HabitUiState(
    val workHabits: List<Habit> = emptyList(),
    val personalHabits: List<Habit> = emptyList(),
    val todayCompletions: List<HabitCompletion> = emptyList(),
    val completedHabitsCount: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null
)

class HabitViewModel(private val repository: HabitRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(HabitUiState())
    val uiState: StateFlow<HabitUiState> = _uiState.asStateFlow()

    init {
        loadHabits()
        loadTodayCompletions()
    }

    private fun loadHabits() {
        viewModelScope.launch {
            repository.getWorkHabits().collect { workHabits ->
                _uiState.value = _uiState.value.copy(workHabits = workHabits)
            }
        }
        viewModelScope.launch {
            repository.getPersonalHabits().collect { personalHabits ->
                _uiState.value = _uiState.value.copy(personalHabits = personalHabits)
            }
        }
    }

    private fun loadTodayCompletions() {
        viewModelScope.launch {
            val todayMs = System.currentTimeMillis()
            repository.getCompletionsByDate(todayMs).collect { completions ->
                _uiState.value = _uiState.value.copy(todayCompletions = completions)
            }
            val count = repository.getCompletedHabitsCountForDate(todayMs)
            _uiState.value = _uiState.value.copy(completedHabitsCount = count)
        }
    }

    fun addHabit(habit: Habit) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)
                repository.addHabit(habit)
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message,
                    isLoading = false
                )
            }
        }
    }

    fun markHabitComplete(habitId: Long) {
        viewModelScope.launch {
            try {
                val todayMs = System.currentTimeMillis()
                repository.markHabitComplete(habitId, todayMs)
                loadTodayCompletions()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }
}
