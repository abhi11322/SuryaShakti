// File: app/src/main/java/com/suryashakti/solarmonitor/data/local/EnergyDatabase.kt

package com.suryashakti.solarmonitor.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * Single Room database instance for the application.
 * Bump [version] and provide a [Migration] whenever the schema changes.
 */
@Database(
    entities = [EnergyEntity::class],
    version = 1,
    exportSchema = false
)
abstract class EnergyDatabase : RoomDatabase() {
    abstract fun energyDao(): EnergyDao
}
