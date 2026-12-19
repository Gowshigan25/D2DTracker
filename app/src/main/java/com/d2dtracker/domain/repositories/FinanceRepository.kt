package com.d2dtracker.domain.repositories

import com.d2dtracker.data.database.daos.AccountDao
import com.d2dtracker.data.database.daos.ExpenseCategoryDao
import com.d2dtracker.data.database.daos.TransactionDao
import com.d2dtracker.data.database.entities.Account
import com.d2dtracker.data.database.entities.ExpenseCategory
import com.d2dtracker.data.database.entities.Transaction
import kotlinx.coroutines.flow.Flow

class FinanceRepository(
    private val accountDao: AccountDao,
    private val transactionDao: TransactionDao,
    private val categoryDao: ExpenseCategoryDao
) {
    fun getAllAccounts(): Flow<List<Account>> = accountDao.getAllActiveAccounts()

    suspend fun addAccount(account: Account) {
        accountDao.insertAccount(account)
    }

    suspend fun updateAccount(account: Account) {
        accountDao.updateAccount(account)
    }

    suspend fun deleteAccount(account: Account) {
        accountDao.deleteAccount(account)
    }

    fun getTotalBalance(): Flow<Double?> = accountDao.getTotalBalance()

    suspend fun addTransaction(transaction: Transaction) {
        transactionDao.insertTransaction(transaction)
        val account = accountDao.getAccountById(transaction.accountId) ?: return
        val newBalance = if (transaction.type == "INCOME") {
            account.balance + transaction.amount
        } else {
            account.balance - transaction.amount
        }
        accountDao.updateBalance(transaction.accountId, newBalance)
    }

    fun getTransactionsByAccount(accountId: Long): Flow<List<Transaction>> =
        transactionDao.getTransactionsByAccount(accountId)

    fun getTransactionsByDateRange(startMs: Long, endMs: Long): Flow<List<Transaction>> =
        transactionDao.getTransactionsByDateRange(startMs, endMs)

    fun getTransactionsByType(type: String, startMs: Long, endMs: Long): Flow<List<Transaction>> =
        transactionDao.getTransactionsByType(type, startMs, endMs)

    suspend fun getTotalExpenses(startMs: Long, endMs: Long): Double? =
        transactionDao.getTotalByType("EXPENSE", startMs, endMs)

    suspend fun getTotalIncome(startMs: Long, endMs: Long): Double? =
        transactionDao.getTotalByType("INCOME", startMs, endMs)

    fun getMonthlyExpenseFlow(startMs: Long, endMs: Long): Flow<Double?> =
        transactionDao.getTotalByTypeFlow("EXPENSE", startMs, endMs)

    fun getMonthlyIncomeFlow(startMs: Long, endMs: Long): Flow<Double?> =
        transactionDao.getTotalByTypeFlow("INCOME", startMs, endMs)

    fun getRecentTransactions(limit: Int = 10): Flow<List<Transaction>> =
        transactionDao.getRecentTransactions(limit)

    fun getActiveCategories(): Flow<List<ExpenseCategory>> = categoryDao.getActiveCategories()
}

