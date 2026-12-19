package com.d2dtracker.presentation.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.d2dtracker.presentation.ui.screens.HomeScreen
import com.d2dtracker.presentation.ui.screens.HabitsScreen
import com.d2dtracker.presentation.ui.screens.FinanceScreen
import com.d2dtracker.presentation.ui.screens.JournalScreen
import com.d2dtracker.presentation.ui.screens.GoalsScreen
import com.d2dtracker.presentation.ui.screens.SettingsScreen
import com.d2dtracker.presentation.ui.screens.SplashScreen
import com.d2dtracker.presentation.ui.screens.TodosScreen
import com.d2dtracker.presentation.viewmodels.FinanceViewModel
import com.d2dtracker.presentation.viewmodels.GoalViewModel
import com.d2dtracker.presentation.viewmodels.HabitViewModel
import com.d2dtracker.presentation.viewmodels.JournalViewModel
import com.d2dtracker.presentation.viewmodels.SettingsViewModel
import com.d2dtracker.presentation.viewmodels.TodoViewModel

sealed class NavScreen(val route: String) {
    object Splash : NavScreen("splash")
    object Home : NavScreen("home")
    object Finance : NavScreen("finance")
    object Habits : NavScreen("habits")
    object Journal : NavScreen("journal")
    object Goals : NavScreen("goals")
    object Todos : NavScreen("todos")
    object Settings : NavScreen("settings")
}

@Composable
fun AppNavigation(
    financeViewModel: FinanceViewModel,
    habitViewModel: HabitViewModel,
    journalViewModel: JournalViewModel,
    goalViewModel: GoalViewModel,
    todoViewModel: TodoViewModel,
    settingsViewModel: SettingsViewModel
) {
    val navController = rememberNavController()
    var currentScreen by remember { mutableStateOf(NavScreen.Splash.route) }

    Scaffold(
        bottomBar = {
            if (currentScreen != NavScreen.Splash.route) {
                NavigationBar {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { Text("Home") },
                        selected = currentScreen == NavScreen.Home.route,
                        onClick = {
                            currentScreen = NavScreen.Home.route
                            navController.navigate(NavScreen.Home.route) {
                                popUpTo(NavScreen.Home.route) { inclusive = true }
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Text("⭐") },
                        label = { Text("Habits") },
                        selected = currentScreen == NavScreen.Habits.route,
                        onClick = {
                            currentScreen = NavScreen.Habits.route
                            navController.navigate(NavScreen.Habits.route) {
                                popUpTo(NavScreen.Home.route)
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Text("💰") },
                        label = { Text("Finance") },
                        selected = currentScreen == NavScreen.Finance.route,
                        onClick = {
                            currentScreen = NavScreen.Finance.route
                            navController.navigate(NavScreen.Finance.route) {
                                popUpTo(NavScreen.Home.route)
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Text("📔") },
                        label = { Text("Journal") },
                        selected = currentScreen == NavScreen.Journal.route,
                        onClick = {
                            currentScreen = NavScreen.Journal.route
                            navController.navigate(NavScreen.Journal.route) {
                                popUpTo(NavScreen.Home.route)
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Text("🎯") },
                        label = { Text("Goals") },
                        selected = currentScreen == NavScreen.Goals.route,
                        onClick = {
                            currentScreen = NavScreen.Goals.route
                            navController.navigate(NavScreen.Goals.route) {
                                popUpTo(NavScreen.Home.route)
                            }
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = NavScreen.Splash.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(NavScreen.Splash.route) {
                SplashScreen(
                    onFinished = {
                        currentScreen = NavScreen.Home.route
                        navController.navigate(NavScreen.Home.route) {
                            popUpTo(NavScreen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(NavScreen.Home.route) {
                currentScreen = NavScreen.Home.route
                HomeScreen(
                    financeViewModel = financeViewModel,
                    habitViewModel = habitViewModel,
                    journalViewModel = journalViewModel,
                    goalViewModel = goalViewModel,
                    todoViewModel = todoViewModel,
                    onNavigateToFinance = { navController.navigate(NavScreen.Finance.route) },
                    onNavigateToHabits = { navController.navigate(NavScreen.Habits.route) },
                    onNavigateToJournal = { navController.navigate(NavScreen.Journal.route) },
                    onNavigateToGoals = { navController.navigate(NavScreen.Goals.route) },
                    onNavigateToTodos = { navController.navigate(NavScreen.Todos.route) },
                    onNavigateToSettings = { navController.navigate(NavScreen.Settings.route) }
                )
            }
            composable(NavScreen.Habits.route) {
                currentScreen = NavScreen.Habits.route
                HabitsScreen(
                    viewModel = habitViewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable(NavScreen.Finance.route) {
                currentScreen = NavScreen.Finance.route
                FinanceScreen(
                    viewModel = financeViewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable(NavScreen.Journal.route) {
                currentScreen = NavScreen.Journal.route
                JournalScreen(
                    viewModel = journalViewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable(NavScreen.Goals.route) {
                currentScreen = NavScreen.Goals.route
                GoalsScreen(
                    viewModel = goalViewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable(NavScreen.Todos.route) {
                currentScreen = NavScreen.Todos.route
                TodosScreen(
                    viewModel = todoViewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable(NavScreen.Settings.route) {
                currentScreen = NavScreen.Settings.route
                SettingsScreen(
                    viewModel = settingsViewModel,
                    onBackClick = { navController.popBackStack() },
                    onResetComplete = {
                        navController.navigate(NavScreen.Home.route) {
                            popUpTo(NavScreen.Home.route) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
