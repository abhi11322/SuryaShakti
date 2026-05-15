package com.suryashakti.solarmonitor.viewmodel

// File: app/src/main/java/com/suryashakti/solarmonitor/viewmodel/EnergyViewModel.kt


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.suryashakti.solarmonitor.data.local.EnergyEntity
import com.suryashakti.solarmonitor.data.remote.WeatherState
import com.suryashakti.solarmonitor.data.repository.EnergyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

// ──────────────────────────────────────────────────────────────
// UI State
// ──────────────────────────────────────────────────────────────

data class DashboardUiState(
    val totalGeneration:  Double = 0.0,
    val totalConsumption: Double = 0.0,
    val totalSavings:     Double = 0.0,
    val netEnergy:        Double = 0.0,
    val isProsumer:       Boolean = false,
    val entryCount:       Int = 0,
    val showInputDialog:  Boolean = false,
    val isInsertingData:  Boolean = false,
    val snackbarMessage:  String? = null
)

// ──────────────────────────────────────────────────────────────
// ViewModel
// ──────────────────────────────────────────────────────────────

@HiltViewModel
class EnergyViewModel @Inject constructor(
    private val repository: EnergyRepository
) : ViewModel() {

    // ── Energy list (all entries, newest first) ──────────────

    val energyList: StateFlow<List<EnergyEntity>> = repository.allEnergyData
        .stateIn(
            scope         = viewModelScope,
            started       = SharingStarted.WhileSubscribed(5_000),
            initialValue  = emptyList()
        )

    // ── Dashboard aggregates ─────────────────────────────────

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    // ── Weather state ────────────────────────────────────────

    private val _weatherState = MutableStateFlow(WeatherState(isLoading = true))
    val weatherState: StateFlow<WeatherState> = _weatherState.asStateFlow()

    // ── Init: collect DB aggregates + fetch weather ──────────

    init {
        collectAggregates()
        fetchWeather()
    }

    private fun collectAggregates() {
        // Total generation
        viewModelScope.launch {
            repository.totalGeneration.collect { gen ->
                val g = gen ?: 0.0
                _uiState.update { state ->
                    val net = g - state.totalConsumption
                    state.copy(
                        totalGeneration = g,
                        netEnergy       = net,
                        isProsumer      = net > 0
                    )
                }
            }
        }
        // Total consumption
        viewModelScope.launch {
            repository.totalConsumption.collect { con ->
                val c = con ?: 0.0
                _uiState.update { state ->
                    val net = state.totalGeneration - c
                    state.copy(
                        totalConsumption = c,
                        netEnergy        = net,
                        isProsumer       = net > 0
                    )
                }
            }
        }
        // Total savings
        viewModelScope.launch {
            repository.totalSavings.collect { sav ->
                _uiState.update { it.copy(totalSavings = sav ?: 0.0) }
            }
        }
        // Entry count
        viewModelScope.launch {
            repository.allEnergyData.collect { list ->
                _uiState.update { it.copy(entryCount = list.size) }
            }
        }
    }

    // ── Weather ──────────────────────────────────────────────

    fun fetchWeather(city: String = "Bengaluru,IN") {
        viewModelScope.launch {
            _weatherState.update { it.copy(isLoading = true) }
            val result = repository.fetchWeather(city)
            _weatherState.update { result }
        }
    }

    // ── Dialog control ───────────────────────────────────────

    fun showInputDialog()  = _uiState.update { it.copy(showInputDialog = true) }
    fun dismissInputDialog() = _uiState.update { it.copy(showInputDialog = false) }

    // ── Data insert ──────────────────────────────────────────

    fun insertEnergyData(
        generation: Double,
        consumption: Double,
        unitRate: Double
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isInsertingData = true) }
            try {
                repository.insertEnergyData(generation, consumption, unitRate)
                _uiState.update {
                    it.copy(
                        isInsertingData = false,
                        showInputDialog = false,
                        snackbarMessage = "✅ Data saved successfully!"
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isInsertingData = false,
                        snackbarMessage = "❌ Error saving data: ${e.localizedMessage}"
                    )
                }
            }
        }
    }

    // ── Delete ───────────────────────────────────────────────

    fun deleteEntry(id: Int) {
        viewModelScope.launch {
            repository.deleteById(id)
            _uiState.update { it.copy(snackbarMessage = "Entry deleted.") }
        }
    }

    // ── Snackbar cleared by UI after showing ─────────────────

    fun clearSnackbar() = _uiState.update { it.copy(snackbarMessage = null) }
}

