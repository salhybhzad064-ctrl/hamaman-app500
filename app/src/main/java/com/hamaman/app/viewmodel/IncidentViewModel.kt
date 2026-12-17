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
    private val repo: IncidentRepository =
        (application as HamAmanApp).repository

    val allIncidents: Flow<List<Incident>> = repo.allIncidents
    val openCount: Flow<Int> = repo.openCount
    val todayIncidents: Flow<List<Incident>> = repo.getTodayIncidents(getStartOfDay())

    private fun getStartOfDay(): Long {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    suspend fun getIncidentById(id: Long): Incident? =
        repo.getById(id)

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
                type = if (type == "NEAR_MISS") {
                    IncidentType.NEAR_MISS
                } else {
                    IncidentType.INCIDENT
                },
                riskLevel = riskLevel,
                status = IncidentStatus.OPEN
            )
            repo.insert(incident)
        }
    }

    fun updateStatus(incident: Incident, status: IncidentStatus) {
        viewModelScope.launch {
            repo.update(incident.copy(status = status))
        }
    }

    fun deleteIncident(incident: Incident) {
        viewModelScope.launch {
            repo.delete(incident)
        }
    }
}
