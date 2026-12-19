@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.d2dtracker.presentation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.d2dtracker.presentation.ui.theme.EnterpriseGradientEnd
import com.d2dtracker.presentation.ui.theme.EnterpriseGradientStart
import com.d2dtracker.presentation.viewmodels.FinanceViewModel
import com.d2dtracker.presentation.viewmodels.GoalViewModel
import com.d2dtracker.presentation.viewmodels.HabitViewModel
import com.d2dtracker.presentation.viewmodels.JournalViewModel
import com.d2dtracker.presentation.viewmodels.TodoViewModel
import com.d2dtracker.utils.CurrencyUtils
import com.d2dtracker.utils.DateUtils
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    financeViewModel: FinanceViewModel,
    habitViewModel: HabitViewModel,
    journalViewModel: JournalViewModel,
    goalViewModel: GoalViewModel,
    todoViewModel: TodoViewModel,
    onNavigateToFinance: () -> Unit,
    onNavigateToHabits: () -> Unit,
    onNavigateToJournal: () -> Unit,
    onNavigateToGoals: () -> Unit,
    onNavigateToTodos: () -> Unit,
    onNavigateToSettings: () -> Unit = {}
) {
    val financeState by financeViewModel.uiState.collectAsState()
    val habitState by habitViewModel.uiState.collectAsState()
    val todoState by todoViewModel.uiState.collectAsState()

    // Live clock, ticks every second so the header always shows the current time.
    var nowMs by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) {
        while (true) {
            nowMs = System.currentTimeMillis()
            delay(1000L)
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToTodos,
                modifier = Modifier.padding(16.dp),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Todo")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero header: date, live time, and the 3 headline stats
            item {
                DashboardHeroHeader(
                    nowMs = nowMs,
                    daysRemaining = DateUtils.getDaysRemainingInMonth(),
                    inHand = financeState.totalBalance,
                    spentThisMonth = financeState.monthlyExpense,
                    onSettingsClick = onNavigateToSettings
                )
            }

            item {
                Text(
                    text = "Overview",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Finance Summary
            item {
                ModuleSummaryCard(
                    icon = Icons.Filled.AccountBalanceWallet,
                    accentColor = MaterialTheme.colorScheme.primary,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    title = "Finance",
                    primaryValue = CurrencyUtils.format(financeState.totalBalance),
                    subtitle = "${financeState.transactions.size} recent transactions",
                    onClick = onNavigateToFinance
                )
            }

            // Habits Summary
            item {
                val totalHabits = habitState.workHabits.size + habitState.personalHabits.size
                ModuleSummaryCard(
                    icon = Icons.Filled.EmojiEvents,
                    accentColor = MaterialTheme.colorScheme.secondary,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    title = "Habits",
                    primaryValue = "${habitState.completedHabitsCount} / $totalHabits completed",
                    subtitle = "Today's progress",
                    progress = if (totalHabits > 0) habitState.completedHabitsCount.toFloat() / totalHabits else 0f,
                    onClick = onNavigateToHabits
                )
            }

            // Todos Summary
            item {
                ModuleSummaryCard(
                    icon = Icons.Filled.Checklist,
                    accentColor = MaterialTheme.colorScheme.tertiary,
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    title = "To-Do",
                    primaryValue = "${todoState.todos.size} active tasks",
                    subtitle = "Tap to view & manage",
                    onClick = onNavigateToTodos
                )
            }

            item {
                Text(
                    text = "Quick Actions",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            item {
                QuickActionsRow(
                    onFinanceClick = onNavigateToFinance,
                    onHabitClick = onNavigateToHabits,
                    onJournalClick = onNavigateToJournal,
                    onGoalClick = onNavigateToGoals
                )
            }

            item { Spacer(modifier = Modifier.height(64.dp)) }
        }
    }
}

/**
 * Premium gradient hero card: greeting, full date, a live clock, and the three
 * headline metrics the user cares about most at a glance (days left in the
 * month, current balance on hand, and amount spent this month).
 */
@Composable
private fun DashboardHeroHeader(
    nowMs: Long,
    daysRemaining: Int,
    inHand: Double,
    spentThisMonth: Double,
    onSettingsClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(EnterpriseGradientStart, EnterpriseGradientEnd)
                )
            )
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        IconButton(
            onClick = onSettingsClick,
            modifier = Modifier.align(Alignment.TopEnd)
        ) {
            Icon(
                imageVector = Icons.Filled.Settings,
                contentDescription = "Settings",
                tint = Color.White
            )
        }
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = greetingForTime(nowMs),
                style = MaterialTheme.typography.labelLarge,
                color = Color.White.copy(alpha = 0.75f)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.CalendarMonth,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = DateUtils.getFullReadableDate(nowMs),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Schedule,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.85f),
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    text = DateUtils.getReadableTime(nowMs),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                HeroStat(
                    modifier = Modifier.weight(1f),
                    value = "$daysRemaining",
                    label = "Days Left",
                    valueColor = Color.White
                )
                HeroVerticalDivider()
                HeroStat(
                    modifier = Modifier.weight(1.3f),
                    value = CurrencyUtils.formatCompact(inHand),
                    label = "In Hand",
                    valueColor = Color(0xFF8BFFB0)
                )
                HeroVerticalDivider()
                HeroStat(
                    modifier = Modifier.weight(1.3f),
                    value = CurrencyUtils.formatCompact(spentThisMonth),
                    label = "Spent (Month)",
                    valueColor = Color(0xFFFFB199)
                )
            }
        }
    }
}

@Composable
private fun HeroVerticalDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(48.dp)
            .background(Color.White.copy(alpha = 0.25f))
    )
}

@Composable
private fun HeroStat(
    modifier: Modifier = Modifier,
    value: String,
    label: String,
    valueColor: Color
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = valueColor,
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.75f)
        )
    }
}

/**
 * A polished, enterprise-style summary row card used for each tracker module
 * on the dashboard (Finance, Habits, To-Do, ...).
 */
@Composable
private fun ModuleSummaryCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accentColor: Color,
    containerColor: Color,
    title: String,
    primaryValue: String,
    subtitle: String,
    progress: Float? = null,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = containerColor,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = accentColor
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = primaryValue,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (progress != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(accentColor.copy(alpha = 0.2f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progress.coerceIn(0f, 1f))
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(accentColor)
                        )
                    }
                }
            }

            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun QuickActionsRow(
    onFinanceClick: () -> Unit,
    onHabitClick: () -> Unit,
    onJournalClick: () -> Unit,
    onGoalClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        QuickActionButton(Icons.Filled.AccountBalanceWallet, "Finance", onFinanceClick, Modifier.weight(1f))
        QuickActionButton(Icons.Filled.CheckCircle, "Habits", onHabitClick, Modifier.weight(1f))
        QuickActionButton(Icons.Filled.MenuBook, "Journal", onJournalClick, Modifier.weight(1f))
        QuickActionButton(Icons.Filled.Flag, "Goals", onGoalClick, Modifier.weight(1f))
    }
}

@Composable
private fun QuickActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(90.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(26.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

private fun greetingForTime(nowMs: Long): String {
    val hour = java.util.Calendar.getInstance().apply { timeInMillis = nowMs }
        .get(java.util.Calendar.HOUR_OF_DAY)
    return when (hour) {
        in 5..11 -> "Good Morning"
        in 12..16 -> "Good Afternoon"
        in 17..20 -> "Good Evening"
        else -> "Good Night"
    }
}
