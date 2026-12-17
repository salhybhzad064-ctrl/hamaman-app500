package com.hamaman.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "incidents")
data class Incident(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val location: String,
    val type: IncidentType,
    val riskLevel: RiskLevel,
    val status: IncidentStatus,
    val timestamp: Long = System.currentTimeMillis()
)

enum class IncidentType { INCIDENT, NEAR_MISS }

enum class RiskLevel(val labelFa: String) {
    LOW("کم"),
    MEDIUM("متوسط"),
    HIGH("زیاد"),
    CRITICAL("بحرانی")
}

enum class IncidentStatus(val labelFa: String) {
    OPEN("باز"),
    IN_PROGRESS("در حال بررسی"),
    CLOSED("بسته شده")
}
