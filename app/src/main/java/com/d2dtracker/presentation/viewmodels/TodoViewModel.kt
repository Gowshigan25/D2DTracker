package com.d2dtracker.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.d2dtracker.data.database.entities.Todo
import com.d2dtracker.data.database.entities.Task
import com.d2dtracker.data.database.entities.StudySession
import com.d2dtracker.domain.repositories.TodoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val workTasks: List<Task> = emptyList(),
    val personalTasks: List<Task> = emptyList(),
    val studySessions: List<StudySession> = emptyList(),
    val activeStudySession: StudySession? = null,
    val studySubjects: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class TodoViewModel(private val repository: TodoRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    init {
        loadTodos()
        loadTasks()
        loadStudySessions()
    }

    private fun loadTodos() {
        viewModelScope.launch {
            repository.getActiveTodos().collect { todos ->
                _uiState.value = _uiState.value.copy(todos = todos)
            }
        }
    }

    private fun loadTasks() {
        viewModelScope.launch {
            repository.getWorkTasks().collect { workTasks ->
                _uiState.value = _uiState.value.copy(workTasks = workTasks)
            }
        }
        viewModelScope.launch {
            repository.getPersonalTasks().collect { personalTasks ->
                _uiState.value = _uiState.value.copy(personalTasks = personalTasks)
            }
        }
    }

    private fun loadStudySessions() {
        viewModelScope.launch {
            repository.getAllStudySessions().collect { sessions ->
                _uiState.value = _uiState.value.copy(studySessions = sessions)
            }
        }
        viewModelScope.launch {
            repository.getAllStudySubjects().collect { subjects ->
                _uiState.value = _uiState.value.copy(studySubjects = subjects)
            }
        }
    }

    fun addTodo(todo: Todo) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)
                repository.addTodo(todo)
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message,
                    isLoading = false
                )
            }
        }
    }

    fun markTodoComplete(todo: Todo) {
        viewModelScope.launch {
            try {
                val updated = todo.copy(
                    isCompleted = true,
                    completedAtMs = System.currentTimeMillis()
                )
                repository.updateTodo(updated)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun addTask(task: Task) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)
                repository.addTask(task)
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message,
                    isLoading = false
                )
            }
        }
    }

    fun markTaskComplete(task: Task) {
        viewModelScope.launch {
            try {
                val updated = task.copy(isCompleted = !task.isCompleted)
                repository.updateTask(updated)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun startStudySession(subject: String) {
        viewModelScope.launch {
            try {
                val sessionId = repository.startStudySession(subject)
                val session = StudySession(
                    id = sessionId,
                    subject = subject,
                    durationMinutes = 0,
                    startTimeMs = System.currentTimeMillis()
                )
                _uiState.value = _uiState.value.copy(activeStudySession = session)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun endStudySession(durationMinutes: Long) {
        viewModelScope.launch {
            try {
                val session = _uiState.value.activeStudySession ?: return@launch
                repository.endStudySession(session.id, durationMinutes)
                _uiState.value = _uiState.value.copy(activeStudySession = null)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun pauseStudySession() {
        viewModelScope.launch {
            try {
                val session = _uiState.value.activeStudySession ?: return@launch
                repository.pauseStudySession(session.id)
                _uiState.value = _uiState.value.copy(
                    activeStudySession = session.copy(isPaused = true)
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun resumeStudySession() {
        viewModelScope.launch {
            try {
                val session = _uiState.value.activeStudySession ?: return@launch
                repository.resumeStudySession(session.id)
                _uiState.value = _uiState.value.copy(
                    activeStudySession = session.copy(isPaused = false)
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }
}
