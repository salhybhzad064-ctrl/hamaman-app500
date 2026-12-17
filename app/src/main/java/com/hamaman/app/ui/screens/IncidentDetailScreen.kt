package com.hamaman.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hamaman.app.data.entity.Incident
import com.hamaman.app.data.entity.IncidentStatus
import com.hamaman.app.viewmodel.IncidentViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncidentDetailScreen(
    incidentId: Long,
    onBack: () -> Unit,
    viewModel: IncidentViewModel = viewModel()
) {
    val coroutineScope = rememberCoroutineScope()
    var incident by remember { mutableStateOf<Incident?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(incidentId) {
        incident = viewModel.getIncidentById(incidentId)
        isLoading = false
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("جزئیات گزارش") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "بازگشت")
                    }
                },
                actions = {
                    incident?.let { inc ->
                        IconButton(onClick = {
                            coroutineScope.launch {
                                val nextStatus = when (inc.status) {
                                    IncidentStatus.OPEN -> IncidentStatus.IN_PROGRESS
                                    IncidentStatus.IN_PROGRESS -> IncidentStatus.CLOSED
                                    IncidentStatus.CLOSED -> IncidentStatus.OPEN
                                }
                                viewModel.updateStatus(inc, nextStatus)
                                incident = viewModel.getIncidentById(incidentId)
                            }
                        }) {
                            Icon(Icons.Default.Edit, contentDescription = "تغییر وضعیت")
                        }
                        IconButton(onClick = {
                            coroutineScope.launch {
                                viewModel.deleteIncident(inc)
                                onBack()
                            }
                        }) {
                            Icon(Icons.Default.Delete, contentDescription = "حذف")
                        }
                    }
                }
            )
        }
    ) { padding ->
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (incident == null) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("گزارش یافت نشد.")
            }
        } else {
            incident?.let { inc ->
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .padding(16.dp)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(text = inc.title, style = MaterialTheme.typography.titleLarge)
                            Text(text = "موقعیت: ${inc.location}", style = MaterialTheme.typography.bodyMedium)
                            Text(text = "وضعیت: ${inc.status.labelFa}", style = MaterialTheme.typography.bodyMedium)
                            Text(text = "سطح ریسک: ${inc.riskLevel.name}", style = MaterialTheme.typography.bodyMedium)
                            Text(text = "نوع: ${inc.type.name}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }

                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "شرح جزئیات:", style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = inc.description, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
        }
    }
}
