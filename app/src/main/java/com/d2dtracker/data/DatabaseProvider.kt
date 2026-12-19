package com.d2dtracker.data

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.d2dtracker.data.database.AppDatabase
import com.d2dtracker.data.database.daos.ExpenseCategoryDao
import com.d2dtracker.data.database.entities.ExpenseCategory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object DatabaseProvider {
    private var instance: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        return instance ?: synchronized(this) {
            val database = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "d2dtracker_db"
            )
                // App is pre-release/personal use; a schema bump simply recreates
                // the database rather than requiring hand-written migrations.
                .fallbackToDestructiveMigration()
                .addCallback(object : RoomDatabase.Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        CoroutineScope(Dispatchers.IO).launch {
                            instance?.expenseCategoryDao()?.let { seedDefaultCategories(it) }
                        }
                    }
                })
                .build()
            instance = database
            database
        }
    }

    private suspend fun seedDefaultCategories(dao: ExpenseCategoryDao) {
        val expenseCategories = listOf(
            "Food & Dining" to "🍔",
            "Transport" to "🚗",
            "Groceries" to "🛒",
            "Shopping" to "🛍️",
            "Bills & Utilities" to "💡",
            "Rent" to "🏠",
            "Entertainment" to "🎬",
            "Health" to "💊",
            "Education" to "📚",
            "Other" to "📌"
        )
        val incomeCategories = listOf(
            "Salary" to "💼",
            "Business" to "📈",
            "Freelance" to "💻",
            "Gift" to "🎁",
            "Interest" to "🏦",
            "Other Income" to "📌"
        )
        expenseCategories.forEach { (name, emoji) ->
            dao.insertCategory(ExpenseCategory(name = name, type = "EXPENSE", emoji = emoji))
        }
        incomeCategories.forEach { (name, emoji) ->
            dao.insertCategory(ExpenseCategory(name = name, type = "INCOME", emoji = emoji))
        }
    }
}
