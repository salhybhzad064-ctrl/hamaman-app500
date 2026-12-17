package com.hamaman.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.hamaman.app.R
import com.hamaman.app.data.entity.RiskLevel
import com.hamaman.app.ui.theme.riskColor
import com.hamaman.app.viewmodel.IncidentViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncidentFormScreen(
    onBack: () -> Unit,
    onSaved: () -> Unit,
    viewModel: IncidentViewModel = viewModel()
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("INCIDENT") }
    var selectedRisk by remember { mutableStateOf(RiskLevel.LOW) }
    var isSaving by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.incident_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "بازگشت")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Type selector
            Text(stringResource(R.string.incident_type), style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = type == "INCIDENT", onClick = { type = "INCIDENT" }, label = { Text(stringResource(R.string.incident)) })
                FilterChip(selected = type == "NEAR_MISS", onClick = { type = "NEAR_MISS" }, label = { Text(stringResource(R.string.near_miss)) })
            }

            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("عنوان") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text(stringResource(R.string.description)) }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text(stringResource(R.string.location)) }, modifier = Modifier.fillMaxWidth())

            // Risk level selector
            Text(stringResource(R.string.risk_level), style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RiskLevel.values().forEach { level ->
                    FilterChip(
                        selected = selectedRisk == level,
                        onClick = { selectedRisk = level },
                        label = { Text(level.labelFa) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = riskColor(level).copy(alpha = 0.2f)
                        )
                    })
                }
            }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        viewModel.saveIncident(title, description, location, type, selectedRisk)
                        onSaved()
                    }
                },
                enabled = title.isNotBlank() && !isSaving,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.save_incident))
            }
        }
    }
}
