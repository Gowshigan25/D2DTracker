package com.d2dtracker.domain.repositories

import com.d2dtracker.data.database.daos.GoalDao
import com.d2dtracker.data.database.daos.GoalProgressDao
import com.d2dtracker.data.database.entities.Goal
import com.d2dtracker.data.database.entities.GoalProgress
import kotlinx.coroutines.flow.Flow

class GoalRepository(
    private val goalDao: GoalDao,
    private val progressDao: GoalProgressDao
) {
    suspend fun addGoal(goal: Goal) {
        goalDao.insertGoal(goal)
    }

    suspend fun updateGoal(goal: Goal) {
        goalDao.updateGoal(goal)
    }

    suspend fun deleteGoal(goal: Goal) {
        goalDao.deleteGoal(goal)
    }

    fun getActiveGoals(): Flow<List<Goal>> = goalDao.getActiveGoals()

    fun getGoalsByCategory(category: String): Flow<List<Goal>> =
        goalDao.getGoalsByCategory(category)

    fun getGoalsByStatus(status: String): Flow<List<Goal>> =
        goalDao.getGoalsByStatus(status)

    fun getAllGoals(): Flow<List<Goal>> = goalDao.getAllGoals()

    suspend fun updateProgress(goalId: Long, progressPercent: Int, notes: String = "") {
        val progress = GoalProgress(
            goalId = goalId,
            progressPercent = progressPercent,
            notes = notes
        )
        progressDao.insertProgress(progress)
    }

    suspend fun getLatestProgress(goalId: Long): GoalProgress? =
        progressDao.getLatestProgress(goalId)

    fun getProgressHistory(goalId: Long): Flow<List<GoalProgress>> =
        progressDao.getProgressHistory(goalId)
}
