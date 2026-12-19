package com.d2dtracker.data.database.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.d2dtracker.data.database.entities.Todo
import com.d2dtracker.data.database.entities.Task
import com.d2dtracker.data.database.entities.StudySession
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTodo(todo: Todo): Long

    @Update
    suspend fun updateTodo(todo: Todo)

    @Delete
    suspend fun deleteTodo(todo: Todo)

    @Query("SELECT * FROM todos WHERE id = :id")
    suspend fun getTodoById(id: Long): Todo?

    @Query("SELECT * FROM todos WHERE dueDateMs = :dateMs ORDER BY priority DESC, dueDateMs ASC")
    fun getTodosByDate(dateMs: Long): Flow<List<Todo>>

    @Query("SELECT * FROM todos WHERE dueDateMs >= :startMs AND dueDateMs < :endMs ORDER BY priority DESC, dueDateMs ASC")
    fun getTodosByDateRange(startMs: Long, endMs: Long): Flow<List<Todo>>

    @Query("SELECT * FROM todos WHERE isCompleted = 0 ORDER BY priority DESC, dueDateMs ASC")
    fun getActiveTodos(): Flow<List<Todo>>

    @Query("SELECT * FROM todos ORDER BY createdAtMs DESC")
    fun getAllTodos(): Flow<List<Todo>>

    @Query("SELECT COUNT(*) FROM todos WHERE isCompleted = 0")
    fun getActiveTodoCount(): Flow<Int>
}

@Dao
interface TaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task): Long

    @Update
    suspend fun updateTask(task: Task)

    @Delete
    suspend fun deleteTask(task: Task)

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskById(id: Long): Task?

    @Query("SELECT * FROM tasks WHERE type = :type ORDER BY createdAtMs DESC")
    fun getTasksByType(type: String): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE type = :type AND isCompleted = 0 ORDER BY createdAtMs DESC")
    fun getActiveTasksByType(type: String): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE isCompleted = 0 ORDER BY createdAtMs DESC")
    fun getActiveTasks(): Flow<List<Task>>

    @Query("SELECT * FROM tasks ORDER BY createdAtMs DESC")
    fun getAllTasks(): Flow<List<Task>>

    @Query("SELECT COUNT(*) FROM tasks WHERE isCompleted = 0")
    fun getActiveTaskCount(): Flow<Int>
}

@Dao
interface StudySessionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: StudySession): Long

    @Update
    suspend fun updateSession(session: StudySession)

    @Delete
    suspend fun deleteSession(session: StudySession)

    @Query("SELECT * FROM study_sessions WHERE id = :id")
    suspend fun getSessionById(id: Long): StudySession?

    @Query("SELECT * FROM study_sessions WHERE subject = :subject ORDER BY startTimeMs DESC")
    fun getSessionsBySubject(subject: String): Flow<List<StudySession>>

    @Query("SELECT * FROM study_sessions WHERE startTimeMs >= :startMs AND startTimeMs < :endMs ORDER BY startTimeMs DESC")
    fun getSessionsByDateRange(startMs: Long, endMs: Long): Flow<List<StudySession>>

    @Query("SELECT * FROM study_sessions ORDER BY startTimeMs DESC")
    fun getAllSessions(): Flow<List<StudySession>>

    @Query("SELECT SUM(durationMinutes) FROM study_sessions WHERE subject = :subject")
    suspend fun getTotalDurationBySubject(subject: String): Long?

    @Query("SELECT * FROM study_sessions ORDER BY startTimeMs DESC LIMIT 1")
    suspend fun getLatestSession(): StudySession?

    @Query("SELECT DISTINCT subject FROM study_sessions ORDER BY subject ASC")
    fun getAllSubjects(): Flow<List<String>>
}
