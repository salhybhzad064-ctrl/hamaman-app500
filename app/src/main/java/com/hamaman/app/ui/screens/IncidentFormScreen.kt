package com.hamaman.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hamaman.app.data.entity.RiskLevel
import com.hamaman.app.ui.theme.riskColor
import com.hamaman.app.viewmodel.IncidentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncidentFormScreen(
    onBack: () -> Unit,
    onSaved: () -> Unit,
    incidentViewModel: IncidentViewModel = viewModel()
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("") }
    var selectedRisk by remember { mutableStateOf(RiskLevel.MEDIUM) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ثبت رویداد جدید") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "بازگشت")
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
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("عنوان رویداد") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("شرح رویداد") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("محل وقوع") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = type,
                onValueChange = { type = it },
                label = { Text("نوع رویداد (حادثه / شبه‌حادثه)") },
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "سطح ریسک",
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                RiskLevel.values().forEach { level ->
                    FilterChip(
                        selected = selectedRisk == level,
                        onClick = { selectedRisk = level },
                        label = { Text(level.labelFa) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = riskColor(level).copy(alpha = 0.2f)
                        )
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        incidentViewModel.saveIncident(title, description, location, type, selectedRisk)
                        onSaved()
                    }
                },
                enabled = title.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("ثبت و ذخیره رویداد")
            }
        }
    }
}
