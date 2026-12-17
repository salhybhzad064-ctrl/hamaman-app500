package com.hamaman.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.hamaman.app.data.database.HamAmanDatabase
import com.hamaman.app.data.entity.Incident
import com.hamaman.app.data.entity.RiskLevel
import com.hamaman.app.data.repository.IncidentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IncidentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: IncidentRepository
    val allIncidents: StateFlow<List<Incident>>

    init {
        val dao = HamAmanDatabase.getDatabase(application).incidentDao()
        repository = IncidentRepository(dao)
        allIncidents = repository.allIncidents.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun getIncidentById(id: Long): Flow<Incident?> {
        return repository.getIncidentById(id)
    }

    fun saveIncident(
        title: String,
        description: String,
        location: String,
        type: String,
        riskLevel: RiskLevel
    ) {
        viewModelScope.launch {
            val incident = Incident(
                title = title,
                description = description,
                location = location,
                type = type,
                riskLevel = riskLevel
            )
            repository.insert(incident)
        }
    }

    fun deleteIncident(incident: Incident) {
        viewModelScope.launch {
            repository.delete(incident)
        }
    }
}
