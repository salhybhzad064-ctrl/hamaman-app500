package com.hamaman.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hamaman.app.R
import com.hamaman.app.data.entity.RiskLevel
import com.hamaman.app.ui.theme.riskColor
import com.hamaman.app.viewmodel.IncidentViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onAddIncident: () -> Unit,
    onViewList: () -> Unit,
    onIncidentClick: (Long) -> Unit,
    viewModel: IncidentViewModel = viewModel()
) {
    val allIncidents by viewModel.allIncidents.collectAsState(initial = emptyList())
    val openCount by viewModel.openCount.collectAsState(initial = 0)

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(stringResource(R.string.dashboard_title)) })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddIncident) {
                Icon(Icons.Default.Add, contentDescription = "افزودن")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Stats Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = stringResource(R.string.total_incidents),
                    value = allIncidents.size.toString(),
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = stringResource(R.string.open_incidents),
                    value = openCount.toString(),
                    modifier = Modifier.weight(1f)
                )
            }

            // Risk distribution
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("توزیع سطح ریسک", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    RiskLevel.values().forEach { level ->
                        val count = allIncidents.count { it.riskLevel == level }
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(level.labelFa)
                            Text(count.toString())
                        }
                    }
                }
            }

            OutlinedButton(
                onClick = onViewList,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.List, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.incidents_list))
            }
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(title, style = MaterialTheme.typography.bodySmall)
        }
    }
}
