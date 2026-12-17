package com.hamaman.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.hamaman.app.data.database.HamAmanDatabase
import com.hamaman.app.data.entity.Incident
import com.hamaman.app.data.entity.IncidentStatus
import com.hamaman.app.data.entity.RiskLevel
import com.hamaman.app.data.entity.IncidentType
import com.hamaman.app.data.repository.IncidentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class IncidentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: IncidentRepository
    val allIncidents: Flow<List<Incident>>

    init {
        val dao = HamAmanDatabase.getDatabase(application).incidentDao()
        repository = IncidentRepository(dao)
        allIncidents = repository.allIncidents
    }

    val openCount: Flow<Int> = allIncidents.map { list ->
        list.count { it.status == IncidentStatus.OPEN }
    }

    // اصلاح نام متد از getById به getIncidentById برای هماهنگی با Screenها
    suspend fun getIncidentById(id: Long): Incident? {
        return repository.getById(id)
    }

    // متد ذخیره که در IncidentFormScreen استفاده کردیم
    fun saveIncident(title: String, description: String, location: String, type: String, riskLevel: RiskLevel) {
        viewModelScope.launch {
            val newIncident = Incident(
                title = title,
                description = description,
                location = location,
                riskLevel = riskLevel,
                // در اینجا فرض شده که IncidentType یک Enum ساده یا کلاس است
                type = IncidentType.ACCIDENT, 
                timestamp = System.currentTimeMillis()
            )
            repository.insert(newIncident)
        }
    }

    fun updateStatus(incident: Incident, status: IncidentStatus) {
        viewModelScope.launch {
            val updatedIncident = incident.copy(status = status)
            repository.update(updatedIncident)
        }
    }

    fun deleteIncident(incident: Incident) {
        viewModelScope.launch {
            repository.delete(incident)
        }
    }
}
