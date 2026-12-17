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

class IncidentViewModel(application: Application) : AndroidViewModel(application) {

    // دریافت repository مستقیماً از Application (یا ساختار درست دیتابیس)
    private val repository: IncidentRepository = (application as HamAmanApp).repository

    val allIncidents: Flow<List<Incident>> = repository.allIncidents
    val openCount: Flow<Int> = repository.openCount

    suspend fun getIncidentById(id: Long): Incident? {
        return repository.getById(id)
    }

    fun saveIncident(
        title: String,
        description: String,
        location: String,
        type: IncidentType,
        riskLevel: RiskLevel
    ) {
        viewModelScope.launch {
            val newIncident = Incident(
                title = title,
                description = description,
                location = location,
                type = type, // استفاده از نوع ورودی صحیح
                riskLevel = riskLevel,
                status = IncidentStatus.OPEN // مقداردهی الزامی وضعیت اولیه حادثه
            )
            repository.insert(newIncident)
        }
    }

    fun updateIncidentStatus(incident: Incident, status: IncidentStatus) {
        viewModelScope.launch {
            val updated = incident.copy(status = status)
            repository.update(updated)
        }
    }

    fun deleteIncident(incident: Incident) {
        viewModelScope.launch {
            repository.delete(incident)
        }
    }
}
