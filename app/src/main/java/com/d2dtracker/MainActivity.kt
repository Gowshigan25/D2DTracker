package com.d2dtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.d2dtracker.data.DatabaseProvider
import com.d2dtracker.domain.repositories.FinanceRepository
import com.d2dtracker.domain.repositories.GoalRepository
import com.d2dtracker.domain.repositories.HabitRepository
import com.d2dtracker.domain.repositories.JournalRepository
import com.d2dtracker.domain.repositories.TodoRepository
import com.d2dtracker.presentation.ui.navigation.AppNavigation
import com.d2dtracker.presentation.ui.theme.D2DTrackerTheme
import com.d2dtracker.presentation.viewmodels.FinanceViewModel
import com.d2dtracker.presentation.viewmodels.GoalViewModel
import com.d2dtracker.presentation.viewmodels.HabitViewModel
import com.d2dtracker.presentation.viewmodels.JournalViewModel
import com.d2dtracker.presentation.viewmodels.SettingsViewModel
import com.d2dtracker.presentation.viewmodels.TodoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize database and repositories
        val database = DatabaseProvider.getDatabase(this)

        val accountDao = database.accountDao()
        val transactionDao = database.transactionDao()
        val expenseCategoryDao = database.expenseCategoryDao()
        val habitDao = database.habitDao()
        val habitCompletionDao = database.habitCompletionDao()
        val journalDao = database.journalDao()
        val goalDao = database.goalDao()
        val goalProgressDao = database.goalProgressDao()
        val todoDao = database.todoDao()
        val taskDao = database.taskDao()
        val studySessionDao = database.studySessionDao()

        // Create repositories
        val financeRepository = FinanceRepository(accountDao, transactionDao, expenseCategoryDao)
        val habitRepository = HabitRepository(habitDao, habitCompletionDao)
        val journalRepository = JournalRepository(journalDao)
        val goalRepository = GoalRepository(goalDao, goalProgressDao)
        val todoRepository = TodoRepository(todoDao, taskDao, studySessionDao)

        // Create ViewModels
        val financeViewModel = FinanceViewModel(financeRepository)
        val habitViewModel = HabitViewModel(habitRepository)
        val journalViewModel = JournalViewModel(journalRepository)
        val goalViewModel = GoalViewModel(goalRepository)
        val todoViewModel = TodoViewModel(todoRepository)
        val settingsViewModel = SettingsViewModel(database, expenseCategoryDao)

        setContent {
            D2DTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(
                        financeViewModel = financeViewModel,
                        habitViewModel = habitViewModel,
                        journalViewModel = journalViewModel,
                        goalViewModel = goalViewModel,
                        todoViewModel = todoViewModel,
                        settingsViewModel = settingsViewModel
                    )
                }
            }
        }
    }
}
