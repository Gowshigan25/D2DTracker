package com.d2dtracker.data.database.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.d2dtracker.data.database.entities.Habit
import com.d2dtracker.data.database.entities.HabitCompletion
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabit(habit: Habit): Long

    @Update
    suspend fun updateHabit(habit: Habit)

    @Delete
    suspend fun deleteHabit(habit: Habit)

    @Query("SELECT * FROM habits WHERE id = :id")
    suspend fun getHabitById(id: Long): Habit?

    @Query("SELECT * FROM habits WHERE type = :type AND isActive = 1 ORDER BY name ASC")
    fun getHabitsByType(type: String): Flow<List<Habit>>

    @Query("SELECT * FROM habits WHERE isActive = 1 ORDER BY name ASC")
    fun getAllActiveHabits(): Flow<List<Habit>>

    @Query("SELECT * FROM habits ORDER BY createdAtMs DESC")
    fun getAllHabits(): Flow<List<Habit>>
}

@Dao
interface HabitCompletionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompletion(completion: HabitCompletion): Long

    @Delete
    suspend fun deleteCompletion(completion: HabitCompletion)

    @Query("SELECT * FROM habit_completions WHERE habitId = :habitId ORDER BY completedDateMs DESC")
    fun getCompletionsByHabit(habitId: Long): Flow<List<HabitCompletion>>

    @Query("SELECT * FROM habit_completions WHERE completedDateMs = :dateMs")
    fun getCompletionsByDate(dateMs: Long): Flow<List<HabitCompletion>>

    @Query("SELECT * FROM habit_completions WHERE habitId = :habitId AND completedDateMs BETWEEN :startMs AND :endMs")
    fun getCompletionsByHabitInRange(habitId: Long, startMs: Long, endMs: Long): Flow<List<HabitCompletion>>

    @Query("SELECT COUNT(*) FROM habit_completions WHERE habitId = :habitId AND completedDateMs >= :sinceMs")
    fun getStreakCount(habitId: Long, sinceMs: Long): Flow<Int>

    @Query("SELECT * FROM habit_completions WHERE habitId = :habitId AND completedDateMs = :dateMs LIMIT 1")
    suspend fun getCompletionForDate(habitId: Long, dateMs: Long): HabitCompletion?

    @Query("SELECT COUNT(DISTINCT habitId) FROM habit_completions WHERE completedDateMs = :dateMs")
    suspend fun getCompletedHabitsCount(dateMs: Long): Int
}
