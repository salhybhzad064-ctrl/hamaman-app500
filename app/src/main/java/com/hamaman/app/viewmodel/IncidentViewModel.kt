package com.hamaman.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.hamaman.app.data.local.AppDatabase
import com.hamaman.app.data.local.IncidentEntity
import com.hamaman.app.data.repository.IncidentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IncidentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: IncidentRepository

    val allIncidents: StateFlow<List<IncidentEntity>>
    val openIncidentsCount: StateFlow<Int>

    private val _selectedIncident = MutableStateFlow<IncidentEntity?>(null)
    val selectedIncident: StateFlow<IncidentEntity?> = _selectedIncident.asStateFlow()

    init {
        val incidentDao = AppDatabase.getDatabase(application).incidentDao()
        repository = IncidentRepository(incidentDao)
        
        allIncidents = repository.allIncidents.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
        
        openIncidentsCount = repository.openIncidentsCount.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )
    }

    fun loadIncident(id: Long) {
        viewModelScope.launch {
            _selectedIncident.value = repository.getIncidentById(id)
        }
    }

    fun insertIncident(incident: IncidentEntity, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            repository.insertIncident(incident)
            onComplete?.invoke()
        }
    }

    fun updateIncident(incident: IncidentEntity, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            repository.updateIncident(incident)
            onComplete?.invoke()
        }
    }

    fun deleteIncident(incident: IncidentEntity, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            repository.deleteIncident(incident)
            onComplete?.invoke()
        }
    }

    // متدهای معادل (Alias) برای سازگاری با تمام فراخوانی‌ها
    fun getById(id: Long) = loadIncident(id)
    fun insert(incident: IncidentEntity) = insertIncident(incident)
    fun update(incident: IncidentEntity) = updateIncident(incident)
    fun delete(incident: IncidentEntity) = deleteIncident(incident)
}
