// File: app/src/main/java/com/suryashakti/solarmonitor/data/remote/WeatherApiService.kt

package com.suryashakti.solarmonitor.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit interface for the OpenWeatherMap Current Weather API.
 *
 * Base URL  : https://api.openweathermap.org/data/2.5/
 * Endpoint  : GET weather
 * Free tier : 60 calls/minute, 1,000,000 calls/month
 *
 * Replace [BuildConfig.WEATHER_API_KEY] (app/build.gradle.kts) with
 * your key from https://home.openweathermap.org/api_keys
 */
interface WeatherApiService {

    /**
     * Fetches current weather for a city name.
     *
     * @param city    City name, e.g. "Bengaluru,IN"
     * @param apiKey  Your OpenWeatherMap API key
     * @param units   "metric" → Celsius | "imperial" → Fahrenheit | "standard" → Kelvin
     */
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q")     city: String,
        @Query("appid") apiKey: String ="62aef9552932ad63388c44bdaf6ab747",
        @Query("units") units: String = "metric"
    ): WeatherResponse
}

