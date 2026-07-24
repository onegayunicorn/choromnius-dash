package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [TelemetryEntity::class, PresetEntity::class], version = 1, exportSchema = false)
abstract class ChoromniusDatabase : RoomDatabase() {
    abstract fun telemetryDao(): TelemetryDao
    abstract fun presetDao(): PresetDao

    companion object {
        @Volatile
        private var INSTANCE: ChoromniusDatabase? = null

        fun getDatabase(context: Context): ChoromniusDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ChoromniusDatabase::class.java,
                    "choromnius_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
