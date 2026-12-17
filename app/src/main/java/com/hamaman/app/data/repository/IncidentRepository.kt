package com.hamaman.app.data.repository

import com.hamaman.app.data.dao.IncidentDao
import com.hamaman.app.data.entity.Incident
import kotlinx.coroutines.flow.Flow

class IncidentRepository(private val dao: IncidentDao) {

    val allIncidents: Flow<List<Incident>> = dao.getAllIncidents()
    val openCount: Flow<Int> = dao.getOpenCount()

    fun getTodayIncidents(startOfDay: Long): Flow<List<Incident>> = dao.getTodayIncidents(startOfDay)

    suspend fun getById(id: Long): Incident? = dao.getById(id)

    suspend fun insert(incident: Incident): Long = dao.insert(incident)

    suspend fun update(incident: Incident) = dao.update(incident)

    suspend fun delete(incident: Incident) = dao.delete(incident)
}
