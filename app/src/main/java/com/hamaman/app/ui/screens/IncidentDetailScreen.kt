package com.hamaman.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hamaman.app.R
import com.hamaman.app.data.entity.Incident
import com.hamaman.app.data.entity.IncidentStatus
import com.hamaman.app.ui.theme.riskColor
import com.hamaman.app.viewmodel.IncidentViewModel
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncidentDetailScreen(
    incidentId: Long,
    onBack: () -> Unit,
    viewModel: IncidentViewModel = viewModel()
) {
    var incident by remember { mutableStateOf<Incident?>(null) }
    var isExpandedStatus by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(incidentId) {
        incident = viewModel.getIncidentById(incidentId)
    }

    val currentIncident = incident

    if (currentIncident == null) {
        // Loading or not found
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.incident_detail)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
                    }
                },
                actions = {
                    IconButton(onClick = {
                        viewModel.deleteIncident(currentIncident)
                        onBack()
                    }) {
                        Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.delete))
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = riskColor(currentIncident.riskLevel).copy(alpha = 0.1f)
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = currentIncident.title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (currentIncident.type == com.hamaman.app.data.entity.IncidentType.INCIDENT) "حادثه" else "شبه‌حادثه",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Details Card
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DetailRow(label = stringResource(R.string.location), value = currentIncident.location)
                    
                    val df = SimpleDateFormat("yyyy/MM/dd HH:mm", Locale("fa", "IR"))
                    DetailRow(label = stringResource(R.string.date_time), value = df.format(currentIncident.timestamp))
                    
                    Divider()
                    
                    Text("سطح ریسک", style = MaterialTheme.typography.titleSmall)
                    AssistChip(
                        onClick = { },
                        label = { Text(currentIncident.riskLevel.labelFa) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = riskColor(currentIncident.riskLevel).copy(alpha = 0.2f)
                        )
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("توضیحات", style = MaterialTheme.typography.titleSmall)
                    Text(currentIncident.description, style = MaterialTheme.typography.bodyMedium)
                }
            }

            // Status Control
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("تغییر وضعیت", style = MaterialTheme.typography.titleSmall)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IncidentStatus.values().forEach { status ->
                            FilterChip(
                                selected = currentIncident.status == status,
                                onClick = {
                                    viewModel.updateStatus(currentIncident, status)
                                    incident = currentIncident.copy(status = status)
                                },
                                label = { Text(status.labelFa) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
    }
}
