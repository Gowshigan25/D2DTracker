package com.d2dtracker.domain.repositories

import com.d2dtracker.data.database.daos.TodoDao
import com.d2dtracker.data.database.daos.TaskDao
import com.d2dtracker.data.database.daos.StudySessionDao
import com.d2dtracker.data.database.entities.Todo
import com.d2dtracker.data.database.entities.Task
import com.d2dtracker.data.database.entities.StudySession
import kotlinx.coroutines.flow.Flow

class TodoRepository(
    private val todoDao: TodoDao,
    private val taskDao: TaskDao,
    private val studySessionDao: StudySessionDao
) {
    // Todo Management
    suspend fun addTodo(todo: Todo) {
        todoDao.insertTodo(todo)
    }

    suspend fun updateTodo(todo: Todo) {
        todoDao.updateTodo(todo)
    }

    suspend fun deleteTodo(todo: Todo) {
        todoDao.deleteTodo(todo)
    }

    fun getTodosByDate(dateMs: Long): Flow<List<Todo>> =
        todoDao.getTodosByDate(dateMs)

    fun getActiveTodos(): Flow<List<Todo>> = todoDao.getActiveTodos()

    fun getAllTodos(): Flow<List<Todo>> = todoDao.getAllTodos()

    fun getActiveTodoCount(): Flow<Int> = todoDao.getActiveTodoCount()

    // Task Management (Work/Personal Tasks)
    suspend fun addTask(task: Task) {
        taskDao.insertTask(task)
    }

    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
    }

    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
    }

    fun getWorkTasks(): Flow<List<Task>> = taskDao.getTasksByType("WORK")

    fun getPersonalTasks(): Flow<List<Task>> = taskDao.getTasksByType("PERSONAL")

    fun getActiveWorkTasks(): Flow<List<Task>> = taskDao.getActiveTasksByType("WORK")

    fun getActivePersonalTasks(): Flow<List<Task>> = taskDao.getActiveTasksByType("PERSONAL")

    fun getAllTasks(): Flow<List<Task>> = taskDao.getAllTasks()

    // Study Session Management
    suspend fun startStudySession(subject: String): Long {
        val session = StudySession(
            subject = subject,
            durationMinutes = 0,
            startTimeMs = System.currentTimeMillis()
        )
        return studySessionDao.insertSession(session)
    }

    suspend fun endStudySession(sessionId: Long, durationMinutes: Long) {
        val session = studySessionDao.getSessionById(sessionId) ?: return
        val updated = session.copy(
            durationMinutes = durationMinutes,
            endTimeMs = System.currentTimeMillis()
        )
        studySessionDao.updateSession(updated)
    }

    suspend fun pauseStudySession(sessionId: Long) {
        val session = studySessionDao.getSessionById(sessionId) ?: return
        val updated = session.copy(isPaused = true)
        studySessionDao.updateSession(updated)
    }

    suspend fun resumeStudySession(sessionId: Long) {
        val session = studySessionDao.getSessionById(sessionId) ?: return
        val updated = session.copy(isPaused = false)
        studySessionDao.updateSession(updated)
    }

    fun getStudySessionsBySubject(subject: String): Flow<List<StudySession>> =
        studySessionDao.getSessionsBySubject(subject)

    fun getAllStudySessions(): Flow<List<StudySession>> = studySessionDao.getAllSessions()

    suspend fun getTotalStudyDurationBySubject(subject: String): Long? =
        studySessionDao.getTotalDurationBySubject(subject)

    suspend fun getLatestStudySession(): StudySession? =
        studySessionDao.getLatestSession()

    fun getAllStudySubjects(): Flow<List<String>> = studySessionDao.getAllSubjects()
}
