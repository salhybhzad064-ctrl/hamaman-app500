package com.hamaman.app.data.repository

import com.hamaman.app.data.dao.IncidentDao
import com.hamaman.app.data.entity.Incident
import kotlinx.coroutines.flow.Flow

class IncidentRepository(private val incidentDao: IncidentDao) {

    val allIncidents: Flow<List<Incident>> = incidentDao.getAllIncidents()

    fun getIncidentById(id: Long): Flow<Incident?> {
        return incidentDao.getIncidentById(id)
    }

    suspend fun insert(incident: Incident) {
        incidentDao.insertIncident(incident)
    }

    suspend fun delete(incident: Incident) {
        incidentDao.deleteIncident(incident)
    }
}
