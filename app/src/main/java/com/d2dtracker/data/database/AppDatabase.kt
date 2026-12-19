package com.d2dtracker.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.d2dtracker.data.database.daos.AccountDao
import com.d2dtracker.data.database.daos.ExpenseCategoryDao
import com.d2dtracker.data.database.daos.GoalDao
import com.d2dtracker.data.database.daos.GoalProgressDao
import com.d2dtracker.data.database.daos.HabitCompletionDao
import com.d2dtracker.data.database.daos.HabitDao
import com.d2dtracker.data.database.daos.JournalDao
import com.d2dtracker.data.database.daos.SpendingThresholdDao
import com.d2dtracker.data.database.daos.StudySessionDao
import com.d2dtracker.data.database.daos.TaskDao
import com.d2dtracker.data.database.daos.TodoDao
import com.d2dtracker.data.database.daos.TransactionDao
import com.d2dtracker.data.database.entities.Account
import com.d2dtracker.data.database.entities.ExpenseCategory
import com.d2dtracker.data.database.entities.Goal
import com.d2dtracker.data.database.entities.GoalProgress
import com.d2dtracker.data.database.entities.Habit
import com.d2dtracker.data.database.entities.HabitCompletion
import com.d2dtracker.data.database.entities.JournalEntry
import com.d2dtracker.data.database.entities.SpendingThreshold
import com.d2dtracker.data.database.entities.StudySession
import com.d2dtracker.data.database.entities.Task
import com.d2dtracker.data.database.entities.Todo
import com.d2dtracker.data.database.entities.Transaction

@Database(
    entities = [
        Account::class,
        Transaction::class,
        ExpenseCategory::class,
        SpendingThreshold::class,
        Habit::class,
        HabitCompletion::class,
        StudySession::class,
        JournalEntry::class,
        Goal::class,
        GoalProgress::class,
        Todo::class,
        Task::class
    ],
    version = 2,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun accountDao(): AccountDao
    abstract fun transactionDao(): TransactionDao
    abstract fun expenseCategoryDao(): ExpenseCategoryDao
    abstract fun spendingThresholdDao(): SpendingThresholdDao
    abstract fun habitDao(): HabitDao
    abstract fun habitCompletionDao(): HabitCompletionDao
    abstract fun studySessionDao(): StudySessionDao
    abstract fun journalDao(): JournalDao
    abstract fun goalDao(): GoalDao
    abstract fun goalProgressDao(): GoalProgressDao
    abstract fun todoDao(): TodoDao
    abstract fun taskDao(): TaskDao
}
