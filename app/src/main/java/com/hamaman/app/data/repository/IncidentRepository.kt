package com.hamaman.app.data.repository

import com.hamaman.app.data.dao.IncidentDao
import com.hamaman.app.data.entity.Incident
import kotlinx.coroutines.flow.Flow

class IncidentRepository(private val dao: IncidentDao) {

    val allIncidents: Flow<List<Incident>> = dao.getAllIncidents()
    val openCount: Flow<Int> = dao.getOpenCount()

    fun getTodayIncidents(startOfDay: Long): Flow<List<Incident>> = dao.getTodayIncidents(startOfDay)

    suspend fun getIncidentById(id: Long): Incident? = dao.getById(id)

    suspend fun insertIncident(incident: Incident): Long = dao.insert(incident)

    suspend fun updateIncident(incident: Incident) = dao.update(incident)

    suspend fun deleteIncident(incident: Incident) = dao.delete(incident)
}
