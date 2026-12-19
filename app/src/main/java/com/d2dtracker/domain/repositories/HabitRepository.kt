package com.d2dtracker.domain.repositories

import com.d2dtracker.data.database.daos.HabitDao
import com.d2dtracker.data.database.daos.HabitCompletionDao
import com.d2dtracker.data.database.entities.Habit
import com.d2dtracker.data.database.entities.HabitCompletion
import kotlinx.coroutines.flow.Flow

class HabitRepository(
    private val habitDao: HabitDao,
    private val completionDao: HabitCompletionDao
) {
    fun getWorkHabits(): Flow<List<Habit>> = habitDao.getHabitsByType("WORK")
    
    fun getPersonalHabits(): Flow<List<Habit>> = habitDao.getHabitsByType("PERSONAL")
    
    fun getAllHabits(): Flow<List<Habit>> = habitDao.getAllActiveHabits()

    suspend fun addHabit(habit: Habit) {
        habitDao.insertHabit(habit)
    }

    suspend fun updateHabit(habit: Habit) {
        habitDao.updateHabit(habit)
    }

    suspend fun deleteHabit(habit: Habit) {
        habitDao.deleteHabit(habit)
    }

    suspend fun markHabitComplete(habitId: Long, dateMs: Long) {
        val completion = HabitCompletion(
            habitId = habitId,
            completedDateMs = dateMs
        )
        completionDao.insertCompletion(completion)
    }

    suspend fun getCompletionForDate(habitId: Long, dateMs: Long): HabitCompletion? =
        completionDao.getCompletionForDate(habitId, dateMs)

    fun getCompletionsByHabit(habitId: Long): Flow<List<HabitCompletion>> =
        completionDao.getCompletionsByHabit(habitId)

    fun getCompletionsByDate(dateMs: Long): Flow<List<HabitCompletion>> =
        completionDao.getCompletionsByDate(dateMs)

    suspend fun getCompletedHabitsCountForDate(dateMs: Long): Int =
        completionDao.getCompletedHabitsCount(dateMs)

    fun getStreakCount(habitId: Long, sinceMs: Long): Flow<Int> =
        completionDao.getStreakCount(habitId, sinceMs)
}
