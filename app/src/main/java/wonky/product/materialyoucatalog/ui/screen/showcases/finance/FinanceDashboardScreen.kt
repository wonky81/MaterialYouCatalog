package wonky.product.materialyoucatalog.ui.screen.showcases.finance

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

private enum class FinancePeriod(
    val label: String,
    val balance: String,
    val change: String,
    val income: String,
    val spending: String
) {
    Week("Week", "$8,420.50", "+$285.40", "$1,180", "$894"),
    Month("Month", "$8,420.50", "+$1,245.80", "$4,480", "$2,135")
}

private data class Transaction(
    val title: String,
    val category: String,
    val date: String,
    val amount: String,
    val incoming: Boolean
)

private val sampleTransactions = listOf(
    Transaction("Northstar Studio", "Income", "Today · 10:42 AM", "+$1,280.00", true),
    Transaction("Morning Ritual", "Food", "Today · 8:15 AM", "−$12.50", false),
    Transaction("Metro Transit", "Travel", "Yesterday", "−$4.25", false),
    Transaction("Market Street", "Shopping", "Yesterday", "−$68.90", false),
    Transaction("Monthly salary", "Income", "Oct 28", "+$3,200.00", true)
)

@Composable
fun FinanceDashboardScreen() {
    var period by remember { mutableStateOf(FinancePeriod.Month) }
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Income", "Food", "Travel", "Shopping", "Bills")
    val transactions = sampleTransactions.filter {
        selectedCategory == "All" || it.category == selectedCategory
    }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.surface)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("GOOD MORNING", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    Text("Your finances", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                }
                Surface(shape = CircleShape, color = MaterialTheme.colorScheme.secondaryContainer) {
                    Icon(Icons.Default.MoreHoriz, contentDescription = "More finance options", modifier = Modifier.padding(12.dp))
                }
            }

            Row(modifier = Modifier.fillMaxWidth().padding(top = 18.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SummaryCard("INCOME", period.income, Icons.Default.ArrowDownward, MaterialTheme.colorScheme.secondaryContainer, Modifier.weight(1f))
                SummaryCard("SPENDING", period.spending, Icons.Default.ArrowUpward, MaterialTheme.colorScheme.tertiaryContainer, Modifier.weight(1f))
            }

            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("TOTAL BALANCE", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        Icon(Icons.Default.SwapHoriz, contentDescription = "Transfer")
                    }
                    Text(period.balance, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Text("$${period.change} this ${period.label.lowercase()}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Row(Modifier.fillMaxWidth().padding(top = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FinancePeriod.entries.forEach { option ->
                            FilterChip(selected = period == option, onClick = { period = option }, label = { Text(option.label) })
                        }
                    }
                    BalanceBars(isMonth = period == FinancePeriod.Month)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 22.dp, bottom = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Recent activity", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Button(onClick = { scope.launch { snackbarHostState.showSnackbar("Transfer is a demo action") } }) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Text("  Transfer")
                }
            }
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                categories.forEach { category ->
                    FilterChip(selected = selectedCategory == category, onClick = { selectedCategory = category }, label = { Text(category) })
                }
            }
            if (transactions.isEmpty()) {
                Text("No transactions in this category.", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 20.dp))
                Button(onClick = { selectedCategory = "All" }) { Text("Clear filter") }
            } else {
                transactions.forEach { transaction ->
                    TransactionRow(transaction)
                }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun SummaryCard(title: String, amount: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = color)) {
        Column(Modifier.padding(14.dp)) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Text(title, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(top = 10.dp))
            Text(amount, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun BalanceBars(isMonth: Boolean) {
    val values = if (isMonth) listOf(.34f, .56f, .42f, .76f, .62f, .92f, .70f) else listOf(.48f, .70f, .38f, .88f, .58f, .76f, .96f)
    Row(
        modifier = Modifier.fillMaxWidth().height(92.dp).padding(top = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        values.forEachIndexed { index, value ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height((72 * value).dp)
                    .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                    .background(if (index == values.lastIndex) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primary.copy(alpha = .28f))
            )
        }
    }
}

@Composable
private fun TransactionRow(transaction: Transaction) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.secondaryContainer) {
                Icon(
                    if (transaction.incoming) Icons.Default.ArrowDownward else Icons.Default.ArrowUpward,
                    contentDescription = null,
                    modifier = Modifier.padding(10.dp).size(20.dp)
                )
            }
            Column(Modifier.padding(start = 12.dp)) {
                Text(transaction.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(transaction.date, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Text(transaction.amount, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
    }
}
