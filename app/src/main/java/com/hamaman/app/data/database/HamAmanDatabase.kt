package com.hamaman.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.hamaman.app.data.dao.IncidentDao
import com.hamaman.app.data.entity.Incident

@Database(entities = [Incident::class], version = 1, exportSchema = false)
abstract class HamAmanDatabase : RoomDatabase() {
    abstract fun incidentDao(): IncidentDao

    companion object {
        @Volatile private var INSTANCE: HamAmanDatabase? = null

        fun getInstance(context: Context): HamAmanDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    HamAmanDatabase::class.java,
                    "hamaman_database"
                ).fallbackToDestructiveMigration().build().also { INSTANCE = it }
            }
        }
    }
}
