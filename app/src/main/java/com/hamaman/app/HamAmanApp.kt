package com.hamaman.app

import android.app.Application
import com.hamaman.app.data.database.HamAmanDatabase
import com.hamaman.app.data.repository.IncidentRepository

class HamAmanApp : Application() {
    val database by lazy { HamAmanDatabase.getInstance(this) }
    val repository by lazy { IncidentRepository(database.incidentDao()) }
}
