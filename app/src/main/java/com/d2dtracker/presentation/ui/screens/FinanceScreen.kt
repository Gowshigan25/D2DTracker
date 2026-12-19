@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.d2dtracker.presentation.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.d2dtracker.data.database.entities.Account
import com.d2dtracker.data.database.entities.ExpenseCategory
import com.d2dtracker.data.database.entities.Transaction
import com.d2dtracker.presentation.ui.theme.EnterpriseGradientEnd
import com.d2dtracker.presentation.ui.theme.EnterpriseGradientStart
import com.d2dtracker.presentation.viewmodels.FinanceViewModel
import com.d2dtracker.utils.CurrencyUtils
import com.d2dtracker.utils.DateUtils
import java.util.Calendar

@Composable
fun FinanceScreen(
    viewModel: FinanceViewModel,
    onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var showAddAccountDialog by remember { mutableStateOf(false) }
    var showAddTransactionDialog by remember { mutableStateOf(false) }
    var editingAccount by remember { mutableStateOf<Account?>(null) }
    var selectedTab by remember { mutableStateOf("ACCOUNTS") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Finance") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddTransactionDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Transaction")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Balance Summary — gradient hero card, INR formatted
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.linearGradient(listOf(EnterpriseGradientStart, EnterpriseGradientEnd))
                    )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Total Balance", fontSize = 14.sp, color = Color.White.copy(alpha = 0.8f))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = CurrencyUtils.format(uiState.totalBalance),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Income (Mo.)", fontSize = 11.sp, color = Color.White.copy(alpha = 0.7f))
                            Text(
                                CurrencyUtils.formatCompact(uiState.monthlyIncome),
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF8BFFB0)
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Spent (Mo.)", fontSize = 11.sp, color = Color.White.copy(alpha = 0.7f))
                            Text(
                                CurrencyUtils.formatCompact(uiState.monthlyExpense),
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFFB199)
                            )
                        }
                    }
                }
            }

            // Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TabButton("Accounts", selected = selectedTab == "ACCOUNTS", onClick = { selectedTab = "ACCOUNTS" }, modifier = Modifier.weight(1f))
                TabButton("Transactions", selected = selectedTab == "TRANSACTIONS", onClick = { selectedTab = "TRANSACTIONS" }, modifier = Modifier.weight(1f))
                TabButton("Insights", selected = selectedTab == "INSIGHTS", onClick = { selectedTab = "INSIGHTS" }, modifier = Modifier.weight(1f))
            }

            when (selectedTab) {
                "ACCOUNTS" -> AccountsTab(
                    accounts = uiState.accounts,
                    onAddClick = { showAddAccountDialog = true },
                    onAccountClick = { editingAccount = it }
                )
                "TRANSACTIONS" -> TransactionsList(uiState.transactions)
                else -> InsightsTab(uiState.currentMonthExpenses)
            }
        }
    }

    if (showAddAccountDialog) {
        AddAccountDialog(
            onDismiss = { showAddAccountDialog = false },
            onAdd = { name, type, balance ->
                viewModel.addAccount(Account(name = name, type = type, balance = balance))
                showAddAccountDialog = false
            }
        )
    }

    editingAccount?.let { account ->
        EditAccountDialog(
            account = account,
            onDismiss = { editingAccount = null },
            onSave = { updated ->
                viewModel.updateAccount(updated)
                editingAccount = null
            },
            onDelete = {
                viewModel.deleteAccount(account)
                editingAccount = null
            }
        )
    }

    if (showAddTransactionDialog) {
        if (uiState.accounts.isNotEmpty()) {
            AddTransactionDialog(
                accounts = uiState.accounts,
                categories = uiState.categories,
                onDismiss = { showAddTransactionDialog = false },
                onAdd = { amount, type, category, description, accountId ->
                    val transaction = Transaction(
                        accountId = accountId,
                        amount = amount,
                        type = type,
                        category = category,
                        description = description,
                        dateMs = System.currentTimeMillis()
                    )
                    viewModel.addTransaction(transaction)
                    showAddTransactionDialog = false
                }
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Accounts tab
// ---------------------------------------------------------------------------

@Composable
private fun AccountsTab(
    accounts: List<Account>,
    onAddClick: () -> Unit,
    onAccountClick: (Account) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Add Account")
            }
        }

        if (accounts.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Button(onClick = onAddClick) {
                    Text("Add First Account")
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(accounts) { account ->
                    AccountCard(account, onClick = { onAccountClick(account) })
                }
            }
        }
    }
}

@Composable
private fun AccountCard(account: Account, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = account.name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = account.type,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = "Tap to edit",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = CurrencyUtils.format(account.balance),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Transactions tab
// ---------------------------------------------------------------------------

@Composable
private fun TransactionsList(transactions: List<Transaction>) {
    if (transactions.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("No transactions yet")
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(transactions) { transaction ->
                TransactionCard(transaction)
            }
        }
    }
}

@Composable
private fun TransactionCard(transaction: Transaction) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = transaction.category,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (transaction.description.isNotEmpty()) {
                    Text(
                        text = transaction.description,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = DateUtils.formatDate(transaction.dateMs),
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = CurrencyUtils.formatSigned(transaction.amount, transaction.type == "INCOME"),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (transaction.type == "INCOME")
                    MaterialTheme.colorScheme.primary else
                    MaterialTheme.colorScheme.error
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Insights tab — pie chart + calendar
// ---------------------------------------------------------------------------

private val CATEGORY_PALETTE = listOf(
    Color(0xFF1A237E), Color(0xFF00695C), Color(0xFFE65100), Color(0xFF6A1B9A),
    Color(0xFF0277BD), Color(0xFF2E7D32), Color(0xFFAD1457), Color(0xFF4E342E),
    Color(0xFF37474F), Color(0xFFF9A825)
)

@Composable
private fun InsightsTab(monthlyExpenses: List<Transaction>) {
    if (monthlyExpenses.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "No expenses recorded this month yet.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    val categoryTotals = remember(monthlyExpenses) {
        monthlyExpenses.groupBy { it.category }
            .map { (category, txns) -> category to txns.sumOf { it.amount } }
            .sortedByDescending { it.second }
    }
    val totalSpend = categoryTotals.sumOf { it.second }

    val dailyTotals = remember(monthlyExpenses) {
        monthlyExpenses.groupBy { txn ->
            Calendar.getInstance().apply { timeInMillis = txn.dateMs }.get(Calendar.DAY_OF_MONTH)
        }.mapValues { (_, txns) -> txns.sumOf { it.amount } }
    }

    var selectedDay by remember { mutableStateOf<Int?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "Spending by Category",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        PieChart(
                            data = categoryTotals,
                            colors = CATEGORY_PALETTE,
                            modifier = Modifier.size(140.dp)
                        )
                        Spacer(modifier = Modifier.width(20.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Total: ${CurrencyUtils.format(totalSpend)}",
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                "${categoryTotals.size} categories",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    categoryTotals.forEachIndexed { index, (category, amount) ->
                        val percent = if (totalSpend > 0) (amount / totalSpend * 100) else 0.0
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .clip(CircleShape)
                                    .background(CATEGORY_PALETTE[index % CATEGORY_PALETTE.size])
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                category,
                                modifier = Modifier.weight(1f),
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 13.sp
                            )
                            Text(
                                CurrencyUtils.format(amount),
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "${"%.0f".format(percent)}%",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        item {
            Text(
                "Spending Calendar",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            SpendingCalendar(
                dailyTotals = dailyTotals,
                selectedDay = selectedDay,
                onDaySelected = { selectedDay = if (selectedDay == it) null else it }
            )
        }

        selectedDay?.let { day ->
            item {
                val dayTotal = dailyTotals[day] ?: 0.0
                val dayTxns = monthlyExpenses.filter {
                    Calendar.getInstance().apply { timeInMillis = it.dateMs }.get(Calendar.DAY_OF_MONTH) == day
                }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "Day $day — ${CurrencyUtils.format(dayTotal)} spent (${dayTxns.size} transaction${if (dayTxns.size == 1) "" else "s"})",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        dayTxns.forEach { txn ->
                            Text(
                                "• ${txn.category}: ${CurrencyUtils.format(txn.amount)}",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(48.dp)) }
    }
}

@Composable
private fun PieChart(
    data: List<Pair<String, Double>>,
    colors: List<Color>,
    modifier: Modifier = Modifier
) {
    val total = data.sumOf { it.second }
    Canvas(modifier = modifier) {
        if (total <= 0.0) return@Canvas
        var startAngle = -90f
        val strokeWidthPx = size.minDimension * 0.22f
        data.forEachIndexed { index, (_, amount) ->
            val sweep = (amount / total * 360f).toFloat()
            drawArc(
                color = colors[index % colors.size],
                startAngle = startAngle,
                sweepAngle = sweep,
                useCenter = false,
                style = androidx.compose.ui.graphics.drawscope.Stroke(width = strokeWidthPx),
            )
            startAngle += sweep
        }
    }
}

@Composable
private fun SpendingCalendar(
    dailyTotals: Map<Int, Double>,
    selectedDay: Int?,
    onDaySelected: (Int) -> Unit
) {
    val daysInMonth = DateUtils.getDaysInCurrentMonth()
    val firstDayOffset = remember {
        val cal = Calendar.getInstance()
        cal.set(Calendar.DAY_OF_MONTH, 1)
        // Calendar.DAY_OF_WEEK is 1=Sunday..7=Saturday; convert to 0-based offset
        cal.get(Calendar.DAY_OF_WEEK) - 1
    }
    val maxDaySpend = dailyTotals.values.maxOrNull() ?: 0.0
    val totalCells = firstDayOffset + daysInMonth
    val totalRows = (totalCells + 6) / 7

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                listOf("S", "M", "T", "W", "T", "F", "S").forEach { label ->
                    Text(
                        label,
                        modifier = Modifier.weight(1f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))

            for (row in 0 until totalRows) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    for (col in 0 until 7) {
                        val cellIndex = row * 7 + col
                        val day = cellIndex - firstDayOffset + 1
                        if (day in 1..daysInMonth) {
                            val spend = dailyTotals[day] ?: 0.0
                            val intensity = if (maxDaySpend > 0) (spend / maxDaySpend).coerceIn(0.0, 1.0) else 0.0
                            val isSelected = selectedDay == day
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(3.dp)
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isSelected -> MaterialTheme.colorScheme.primary
                                            spend > 0 -> MaterialTheme.colorScheme.error.copy(alpha = 0.15f + 0.55f * intensity.toFloat())
                                            else -> Color.Transparent
                                        }
                                    )
                                    .clickable { onDaySelected(day) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "$day",
                                    fontSize = 13.sp,
                                    fontWeight = if (spend > 0) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                                    else if (spend > 0) MaterialTheme.colorScheme.error
                                    else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        } else {
                            Box(modifier = Modifier.weight(1f).size(40.dp))
                        }
                    }
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Dialogs
// ---------------------------------------------------------------------------

@Composable
private fun AddAccountDialog(
    onDismiss: () -> Unit,
    onAdd: (name: String, type: String, balance: Double) -> Unit
) {
    var accountName by remember { mutableStateOf("") }
    var accountType by remember { mutableStateOf("BANK") }
    var openingBalance by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Account") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = accountName,
                    onValueChange = { accountName = it },
                    label = { Text("Account Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = openingBalance,
                    onValueChange = { openingBalance = it },
                    label = { Text("Opening Balance (₹)") },
                    singleLine = true,
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (type in listOf("BANK", "WALLET", "CASH")) {
                        TabButton(
                            type,
                            selected = accountType == type,
                            onClick = { accountType = type },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (accountName.isNotBlank()) {
                        val balance = openingBalance.toDoubleOrNull() ?: 0.0
                        onAdd(accountName.trim(), accountType, balance)
                    }
                },
                enabled = accountName.isNotBlank()
            ) { Text("Add") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun EditAccountDialog(
    account: Account,
    onDismiss: () -> Unit,
    onSave: (Account) -> Unit,
    onDelete: () -> Unit
) {
    var name by remember { mutableStateOf(account.name) }
    var balanceText by remember { mutableStateOf(account.balance.toString()) }
    var type by remember { mutableStateOf(account.type) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Account") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Account Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = balanceText,
                    onValueChange = { balanceText = it },
                    label = { Text("Balance (₹)") },
                    singleLine = true,
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (t in listOf("BANK", "WALLET", "CASH")) {
                        TabButton(t, selected = type == t, onClick = { type = t }, modifier = Modifier.weight(1f))
                    }
                }

                TextButton(
                    onClick = { showDeleteConfirm = true },
                    colors = androidx.compose.material3.ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Delete Account")
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (name.isNotBlank()) {
                        onSave(
                            account.copy(
                                name = name.trim(),
                                balance = balanceText.toDoubleOrNull() ?: account.balance,
                                type = type
                            )
                        )
                    }
                },
                enabled = name.isNotBlank()
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Delete ${account.name}?") },
            text = { Text("This cannot be undone. Existing transactions will remain in history but will no longer be linked to an active account.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirm = false
                        onDelete()
                    }
                ) { Text("Delete", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun AddTransactionDialog(
    accounts: List<Account>,
    categories: List<ExpenseCategory>,
    onDismiss: () -> Unit,
    onAdd: (amount: Double, type: String, category: String, description: String, accountId: Long) -> Unit
) {
    var amountText by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("EXPENSE") }
    var selectedCategory by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedAccountId by remember { mutableStateOf(accounts[0].id) }
    var categoryExpanded by remember { mutableStateOf(false) }
    var attemptedSubmit by remember { mutableStateOf(false) }

    val filteredCategories = categories.filter { it.type == type }
    // Reset category if it no longer matches the selected type
    if (selectedCategory.isNotEmpty() && filteredCategories.none { it.name == selectedCategory }) {
        selectedCategory = ""
    }

    val amountValue = amountText.toDoubleOrNull()
    val isAmountValid = amountValue != null && amountValue > 0
    val isCategoryValid = selectedCategory.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Transaction") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TabButton("Income", selected = type == "INCOME", onClick = { type = "INCOME" }, modifier = Modifier.weight(1f))
                    TabButton("Expense", selected = type == "EXPENSE", onClick = { type = "EXPENSE" }, modifier = Modifier.weight(1f))
                }

                OutlinedTextField(
                    value = amountText,
                    onValueChange = { amountText = it },
                    label = { Text("Amount (₹) *") },
                    singleLine = true,
                    isError = attemptedSubmit && !isAmountValid,
                    supportingText = {
                        if (attemptedSubmit && !isAmountValid) Text("Enter a valid amount greater than 0")
                    },
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )

                ExposedDropdownMenuBox(
                    expanded = categoryExpanded,
                    onExpandedChange = { categoryExpanded = it }
                ) {
                    OutlinedTextField(
                        value = selectedCategory,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Category *") },
                        isError = attemptedSubmit && !isCategoryValid,
                        supportingText = {
                            if (attemptedSubmit && !isCategoryValid) Text("Select a category")
                            else if (filteredCategories.isEmpty()) Text("No categories yet — add some from Settings")
                        },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    DropdownMenu(
                        expanded = categoryExpanded,
                        onDismissRequest = { categoryExpanded = false }
                    ) {
                        filteredCategories.forEach { category ->
                            DropdownMenuItem(
                                text = { Text("${category.emoji}  ${category.name}") },
                                onClick = {
                                    selectedCategory = category.name
                                    categoryExpanded = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description (optional)") },
                    modifier = Modifier.fillMaxWidth()
                )

                if (accounts.size > 1) {
                    Text(
                        "Account",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        accounts.forEach { acc ->
                            TabButton(
                                acc.name,
                                selected = selectedAccountId == acc.id,
                                onClick = { selectedAccountId = acc.id },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    attemptedSubmit = true
                    if (isAmountValid && isCategoryValid) {
                        onAdd(amountValue!!, type, selectedCategory, description, selectedAccountId)
                    }
                }
            ) { Text("Add") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
