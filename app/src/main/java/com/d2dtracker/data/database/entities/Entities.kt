package com.d2dtracker.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.time.LocalDateTime

@Entity(tableName = "accounts")
data class Account(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val type: String, // BANK, WALLET, CASH
    val balance: Double = 0.0,
    val currency: String = "USD",
    val createdAtMs: Long = System.currentTimeMillis(),
    val isActive: Boolean = true
)

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val accountId: Long,
    val amount: Double,
    val type: String, // INCOME, EXPENSE
    val category: String,
    val description: String = "",
    val dateMs: Long, // Store as milliseconds
    val timestampMs: Long = System.currentTimeMillis(),
    val isNecessary: Boolean = true,
    val tags: String = "" // comma-separated
)

@Entity(tableName = "expense_categories")
data class ExpenseCategory(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val type: String = "EXPENSE", // EXPENSE or INCOME - which transaction dropdown this shows in
    val emoji: String = "📌",
    val colorHex: String = "#000000",
    val isActive: Boolean = true
)

@Entity(tableName = "spending_thresholds")
data class SpendingThreshold(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val categoryId: Long,
    val monthlyLimit: Double,
    val notifyAtPercent: Int = 80,
    val isActive: Boolean = true
)

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String = "",
    val type: String, // WORK, PERSONAL
    val frequency: String = "DAILY",
    val emoji: String = "⭐",
    val colorHex: String = "#000000",
    val createdAtMs: Long = System.currentTimeMillis(),
    val isActive: Boolean = true
)

@Entity(tableName = "habit_completions")
data class HabitCompletion(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val habitId: Long,
    val completedDateMs: Long,
    val completedAtMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "study_sessions")
data class StudySession(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val subject: String,
    val durationMinutes: Long,
    val startTimeMs: Long,
    val endTimeMs: Long = System.currentTimeMillis(),
    val notes: String = "",
    val isPaused: Boolean = false,
    val pausedDurationMinutes: Long = 0
)

@Entity(tableName = "journal_entries")
data class JournalEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val dateMs: Long,
    val title: String,
    val content: String,
    val mood: String = "NEUTRAL",
    val createdAtMs: Long = System.currentTimeMillis(),
    val updatedAtMs: Long = System.currentTimeMillis(),
    val tags: String = ""
)

@Entity(tableName = "goals")
data class Goal(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val category: String,
    val targetDateMs: Long,
    val createdAtMs: Long = System.currentTimeMillis(),
    val status: String = "ACTIVE",
    val priority: Int = 1
)

@Entity(tableName = "goal_progress")
data class GoalProgress(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val goalId: Long,
    val progressPercent: Int = 0,
    val notes: String = "",
    val updatedAtMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "todos")
data class Todo(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val dueDateMs: Long,
    val priority: Int = 1,
    val isCompleted: Boolean = false,
    val completedAtMs: Long? = null,
    val createdAtMs: Long = System.currentTimeMillis(),
    val tags: String = ""
)

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val type: String, // WORK, PERSONAL
    val isCompleted: Boolean = false,
    val dueDateMs: Long? = null,
    val createdAtMs: Long = System.currentTimeMillis()
)
