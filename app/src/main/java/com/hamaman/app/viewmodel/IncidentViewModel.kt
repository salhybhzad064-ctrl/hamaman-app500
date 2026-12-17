package com.hamaman.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.hamaman.app.HamAmanApp
import com.hamaman.app.data.entity.Incident
import com.hamaman.app.data.entity.IncidentStatus
import com.hamaman.app.data.entity.IncidentType
import com.hamaman.app.data.entity.RiskLevel
import com.hamaman.app.data.repository.IncidentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.util.Calendar

class IncidentViewModel(application: Application) : AndroidViewModel(application) {

    private val repo: IncidentRepository = (application as HamAmanApp).repository

    val allIncidents: Flow<List<Incident>> = repo.allIncidents
    val openCount: Flow<Int> = repo.openCount
    val todayIncidents: Flow<List<Incident>> = repo.getTodayIncidents(getStartOfDay())

    suspend fun getIncidentById(id: Long): Incident? = repo.getById(id)

    fun saveIncident(
        title: String,
        description: String,
        location: String,
        type: IncidentType,
        riskLevel: RiskLevel
    ) {
        viewModelScope.launch {
            repo.insert(
                Incident(
                    title = title,
                    description = description,
                    location = location,
                    type = type,
                    riskLevel = riskLevel,
                    status = IncidentStatus.OPEN
                )
            )
        }
    }

    fun updateStatus(incident: Incident, newStatus: IncidentStatus) {
        viewModelScope.launch {
            repo.update(incident.copy(status = newStatus))
        }
    }

    fun deleteIncident(incident: Incident) {
        viewModelScope.launch {
            repo.delete(incident)
        }
    }

    private fun getStartOfDay(): Long {
        return Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }
}
