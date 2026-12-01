package com.arsolver.app.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(
    innerPadding: PaddingValues,
    onNavigate: (String) -> Unit,
    repository: DashboardRepository = EmptyDashboardRepository(),
) {
    val snapshot = repository.getSnapshot()
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(innerPadding),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Text("AR Solver", style = MaterialTheme.typography.headlineMedium)
            Text("Android-managed profile manager", style = MaterialTheme.typography.bodyLarge)
        }
        item {
            Text("Overview", style = MaterialTheme.typography.titleLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SummaryCard("Instances", snapshot.instanceCount.toString(), Modifier.weight(1f))
                SummaryCard("Installed apps", snapshot.installedPackageCount.toString(), Modifier.weight(1f))
            }
            Spacer(Modifier.height(4.dp))
            Text(
                if (snapshot.instanceCount == 0) "No instances are recorded on this device." else "Counts reflect locally recorded AR Solver data.",
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        item {
            Text("Get started", style = MaterialTheme.typography.titleLarge)
            Text("Phase 1 provides navigation and the application shell. Profile provisioning and app management are not available yet.")
            Spacer(Modifier.height(8.dp))
            Button(onClick = { onNavigate("instances") }, modifier = Modifier.fillMaxWidth()) {
                Text("View instances")
            }
        }
        item {
            Text("Explore", style = MaterialTheme.typography.titleLarge)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { onNavigate("profiles") }, modifier = Modifier.fillMaxWidth()) { Text("Device profiles") }
                Button(onClick = { onNavigate("storage") }, modifier = Modifier.fillMaxWidth()) { Text("Storage & backups") }
                Button(onClick = { onNavigate("diagnostics") }, modifier = Modifier.fillMaxWidth()) { Text("Diagnostics") }
            }
        }
    }
}

@Composable
private fun SummaryCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(Modifier.padding(16.dp)) {
            Text(value, style = MaterialTheme.typography.headlineMedium)
            Text(title, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
