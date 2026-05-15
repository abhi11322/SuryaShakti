// File: app/src/main/java/com/suryashakti/solarmonitor/data/local/EnergyDao.kt

package com.suryashakti.solarmonitor.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for energy entries.
 * All operations are coroutine-friendly; list queries return [Flow]
 * so the UI reacts automatically to database changes.
 */
@Dao
interface EnergyDao {

    /**
     * Insert a new energy record. Replaces on conflict (safe for
     * accidental duplicate IDs during development).
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEnergyData(energyEntity: EnergyEntity)

    /**
     * Returns all energy records ordered by date descending
     * (most recent first). The [Flow] emits a new list whenever
     * the underlying table changes.
     */
    @Query("SELECT * FROM energy_data ORDER BY date DESC")
    fun getAllEnergyData(): Flow<List<EnergyEntity>>

    /**
     * Fetch the most recent entry – useful for the summary card
     * at the top of the dashboard.
     */
    @Query("SELECT * FROM energy_data ORDER BY date DESC LIMIT 1")
    fun getLatestEntry(): Flow<EnergyEntity?>

    /**
     * Aggregate totals for the lifetime summary section.
     */
    @Query("SELECT SUM(generation) FROM energy_data")
    fun getTotalGeneration(): Flow<Double?>

    @Query("SELECT SUM(consumption) FROM energy_data")
    fun getTotalConsumption(): Flow<Double?>

    @Query("SELECT SUM(savings) FROM energy_data")
    fun getTotalSavings(): Flow<Double?>

    /**
     * Delete a single record by id.
     */
    @Query("DELETE FROM energy_data WHERE id = :id")
    suspend fun deleteById(id: Int)

    /**
     * Wipe all records – exposed for testing / reset.
     */
    @Query("DELETE FROM energy_data")
    suspend fun deleteAll()
}

