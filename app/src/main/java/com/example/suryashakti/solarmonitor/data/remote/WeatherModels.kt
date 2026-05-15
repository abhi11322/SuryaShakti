// File: app/src/main/java/com/suryashakti/solarmonitor/data/remote/WeatherModels.kt

package com.suryashakti.solarmonitor.data.remote

import com.google.gson.annotations.SerializedName

// ──────────────────────────────────────────────────────────────
// OpenWeatherMap /weather response model (simplified)
// Full API docs: https://openweathermap.org/current
// ──────────────────────────────────────────────────────────────

data class WeatherResponse(
    @SerializedName("weather") val weather: List<WeatherCondition>,
    @SerializedName("main")    val main: MainWeather,
    @SerializedName("name")    val cityName: String,
    @SerializedName("dt")      val timestamp: Long
)

data class WeatherCondition(
    @SerializedName("id")          val id: Int,
    @SerializedName("main")        val main: String,   // "Clear", "Clouds", "Rain", etc.
    @SerializedName("description") val description: String,
    @SerializedName("icon")        val icon: String
)

data class MainWeather(
    @SerializedName("temp")       val temp: Double,       // Kelvin by default
    @SerializedName("feels_like") val feelsLike: Double,
    @SerializedName("humidity")   val humidity: Int
)

// ──────────────────────────────────────────────────────────────
// App-internal domain model
// ──────────────────────────────────────────────────────────────

/**
 * Maps raw weather data into a simple solar-power level.
 */
enum class SunLevel {
    HIGH,     // Clear sky → maximum generation
    MODERATE, // Partial clouds → reduced generation
    LOW       // Rain / heavy clouds → minimal generation
}

data class WeatherState(
    val cityName: String = "Loading…",
    val condition: String = "",
    val temperatureCelsius: Double = 0.0,
    val humidity: Int = 0,
    val sunLevel: SunLevel = SunLevel.MODERATE,
    val suggestion: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

/**
 * Converts an OpenWeatherMap condition string to a [SunLevel].
 *
 * Weather groups reference:
 * https://openweathermap.org/weather-conditions
 */
fun String.toSunLevel(): SunLevel = when (this.lowercase()) {
    "clear"         -> SunLevel.HIGH
    "clouds"        -> SunLevel.MODERATE
    "drizzle",
    "rain",
    "thunderstorm",
    "snow",
    "atmosphere"    -> SunLevel.LOW
    else            -> SunLevel.MODERATE
}

/**
 * Returns a user-facing suggestion based on the current [SunLevel].
 */
fun SunLevel.toSuggestion(): String = when (this) {
    SunLevel.HIGH     -> "☀️ Ideal time! Run heavy appliances – washing machine, AC, and water heater."
    SunLevel.MODERATE -> "🌤️ Moderate sun. Use appliances carefully and avoid simultaneous heavy loads."
    SunLevel.LOW      -> "🌧️ Low generation expected. Avoid heavy appliances and conserve energy."
}

