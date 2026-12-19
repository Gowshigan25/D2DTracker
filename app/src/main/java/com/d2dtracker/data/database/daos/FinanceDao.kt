package com.d2dtracker.data.database.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.d2dtracker.data.database.entities.Account
import com.d2dtracker.data.database.entities.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface AccountDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAccount(account: Account): Long

    @Update
    suspend fun updateAccount(account: Account)

    @Delete
    suspend fun deleteAccount(account: Account)

    @Query("SELECT * FROM accounts WHERE id = :id")
    suspend fun getAccountById(id: Long): Account?

    @Query("SELECT * FROM accounts WHERE isActive = 1 ORDER BY name ASC")
    fun getAllActiveAccounts(): Flow<List<Account>>

    @Query("SELECT * FROM accounts ORDER BY createdAtMs DESC")
    fun getAllAccounts(): Flow<List<Account>>

    @Query("SELECT SUM(balance) FROM accounts WHERE isActive = 1")
    fun getTotalBalance(): Flow<Double?>

    @Query("UPDATE accounts SET balance = :newBalance WHERE id = :accountId")
    suspend fun updateBalance(accountId: Long, newBalance: Double)
}

@Dao
interface TransactionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: Transaction): Long

    @Update
    suspend fun updateTransaction(transaction: Transaction)

    @Delete
    suspend fun deleteTransaction(transaction: Transaction)

    @Query("SELECT * FROM transactions WHERE id = :id")
    suspend fun getTransactionById(id: Long): Transaction?

    @Query("SELECT * FROM transactions WHERE accountId = :accountId ORDER BY dateMs DESC")
    fun getTransactionsByAccount(accountId: Long): Flow<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE dateMs >= :startMs AND dateMs < :endMs ORDER BY dateMs DESC")
    fun getTransactionsByDateRange(startMs: Long, endMs: Long): Flow<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE type = :type AND dateMs >= :startMs AND dateMs < :endMs ORDER BY dateMs DESC")
    fun getTransactionsByType(type: String, startMs: Long, endMs: Long): Flow<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE category = :category AND dateMs >= :startMs AND dateMs < :endMs ORDER BY dateMs DESC")
    fun getTransactionsByCategory(category: String, startMs: Long, endMs: Long): Flow<List<Transaction>>

    @Query("SELECT SUM(amount) FROM transactions WHERE type = :type AND dateMs >= :startMs AND dateMs < :endMs")
    suspend fun getTotalByType(type: String, startMs: Long, endMs: Long): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE type = :type AND dateMs >= :startMs AND dateMs < :endMs")
    fun getTotalByTypeFlow(type: String, startMs: Long, endMs: Long): Flow<Double?>

    @Query("SELECT * FROM transactions ORDER BY dateMs DESC LIMIT :limit")
    fun getRecentTransactions(limit: Int = 10): Flow<List<Transaction>>
}
