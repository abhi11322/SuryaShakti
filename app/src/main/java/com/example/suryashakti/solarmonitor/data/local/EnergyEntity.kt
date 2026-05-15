// File: app/src/main/java/com/suryashakti/solarmonitor/data/local/EnergyEntity.kt

package com.suryashakti.solarmonitor.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity representing a single solar energy data entry.
 *
 * @param id           Auto-generated primary key
 * @param generation   Solar energy generated in kWh
 * @param consumption  Electricity consumed in kWh
 * @param unitRate     Cost per kWh in ₹
 * @param savings      Calculated net savings in ₹
 * @param date         Entry timestamp (epoch milliseconds)
 */
@Entity(tableName = "energy_data")
data class EnergyEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val generation: Double,
    val consumption: Double,
    val unitRate: Double,
    val savings: Double,
    val date: Long = System.currentTimeMillis()
)
