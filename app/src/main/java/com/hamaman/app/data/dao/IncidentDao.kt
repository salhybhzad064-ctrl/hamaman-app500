package com.hamaman.app.data.dao

import androidx.room.*
import com.hamaman.app.data.entity.Incident
import kotlinx.coroutines.flow.Flow

@Dao
interface IncidentDao {
    @Query("SELECT * FROM incidents ORDER BY timestamp DESC")
    fun getAllIncidents(): Flow<List<Incident>>

    @Query("SELECT * FROM incidents WHERE id = :id")
    suspend fun getById(id: Long): Incident?

    @Query("SELECT * FROM incidents WHERE timestamp >= :startOfDay ORDER BY timestamp DESC")
    fun getTodayIncidents(startOfDay: Long): Flow<List<Incident>>

    @Query("SELECT COUNT(*) FROM incidents WHERE status != 'CLOSED'")
    fun getOpenCount(): Flow<Int>

    @Insert
    suspend fun insert(incident: Incident): Long

    @Update
    suspend fun update(incident: Incident)

    @Delete
    suspend fun delete(incident: Incident)
}
