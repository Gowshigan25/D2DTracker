package com.d2dtracker.data.database.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.d2dtracker.data.database.entities.ExpenseCategory
import com.d2dtracker.data.database.entities.SpendingThreshold
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseCategoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategory(category: ExpenseCategory): Long

    @Update
    suspend fun updateCategory(category: ExpenseCategory)

    @Delete
    suspend fun deleteCategory(category: ExpenseCategory)

    @Query("SELECT * FROM expense_categories WHERE id = :id")
    suspend fun getCategoryById(id: Long): ExpenseCategory?

    @Query("SELECT * FROM expense_categories WHERE isActive = 1 ORDER BY name ASC")
    fun getActiveCategories(): Flow<List<ExpenseCategory>>

    @Query("SELECT * FROM expense_categories WHERE isActive = 1 AND type = :type ORDER BY name ASC")
    fun getActiveCategoriesByType(type: String): Flow<List<ExpenseCategory>>

    @Query("SELECT * FROM expense_categories ORDER BY name ASC")
    fun getAllCategories(): Flow<List<ExpenseCategory>>
}

@Dao
interface SpendingThresholdDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertThreshold(threshold: SpendingThreshold): Long

    @Update
    suspend fun updateThreshold(threshold: SpendingThreshold)

    @Delete
    suspend fun deleteThreshold(threshold: SpendingThreshold)

    @Query("SELECT * FROM spending_thresholds WHERE id = :id")
    suspend fun getThresholdById(id: Long): SpendingThreshold?

    @Query("SELECT * FROM spending_thresholds WHERE categoryId = :categoryId LIMIT 1")
    suspend fun getThresholdByCategory(categoryId: Long): SpendingThreshold?

    @Query("SELECT * FROM spending_thresholds WHERE isActive = 1")
    fun getActiveThresholds(): Flow<List<SpendingThreshold>>

    @Query("SELECT * FROM spending_thresholds")
    fun getAllThresholds(): Flow<List<SpendingThreshold>>
}
