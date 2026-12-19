package com.d2dtracker.data.database.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.d2dtracker.data.database.entities.Goal
import com.d2dtracker.data.database.entities.GoalProgress
import kotlinx.coroutines.flow.Flow

@Dao
interface GoalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGoal(goal: Goal): Long

    @Update
    suspend fun updateGoal(goal: Goal)

    @Delete
    suspend fun deleteGoal(goal: Goal)

    @Query("SELECT * FROM goals WHERE id = :id")
    suspend fun getGoalById(id: Long): Goal?

    @Query("SELECT * FROM goals WHERE status = 'ACTIVE' ORDER BY targetDateMs ASC")
    fun getActiveGoals(): Flow<List<Goal>>

    @Query("SELECT * FROM goals WHERE status = :status ORDER BY targetDateMs ASC")
    fun getGoalsByStatus(status: String): Flow<List<Goal>>

    @Query("SELECT * FROM goals WHERE category = :category AND status = 'ACTIVE' ORDER BY targetDateMs ASC")
    fun getGoalsByCategory(category: String): Flow<List<Goal>>

    @Query("SELECT * FROM goals ORDER BY createdAtMs DESC")
    fun getAllGoals(): Flow<List<Goal>>

    @Query("SELECT * FROM goals WHERE priority = :priority AND status = 'ACTIVE'")
    fun getGoalsByPriority(priority: Int): Flow<List<Goal>>
}

@Dao
interface GoalProgressDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: GoalProgress): Long

    @Update
    suspend fun updateProgress(progress: GoalProgress)

    @Delete
    suspend fun deleteProgress(progress: GoalProgress)

    @Query("SELECT * FROM goal_progress WHERE goalId = :goalId ORDER BY updatedAtMs DESC LIMIT 1")
    suspend fun getLatestProgress(goalId: Long): GoalProgress?

    @Query("SELECT * FROM goal_progress WHERE goalId = :goalId ORDER BY updatedAtMs DESC")
    fun getProgressHistory(goalId: Long): Flow<List<GoalProgress>>

    @Query("SELECT * FROM goal_progress WHERE goalId = :goalId")
    fun getAllProgress(goalId: Long): Flow<List<GoalProgress>>
}
