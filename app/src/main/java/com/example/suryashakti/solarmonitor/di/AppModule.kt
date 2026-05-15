// File: app/src/main/java/com/suryashakti/solarmonitor/di/AppModule.kt

package com.suryashakti.solarmonitor.di

import android.content.Context
import androidx.room.Room
import com.suryashakti.solarmonitor.BuildConfig
import com.suryashakti.solarmonitor.data.local.EnergyDao
import com.suryashakti.solarmonitor.data.local.EnergyDatabase
import com.suryashakti.solarmonitor.data.remote.WeatherApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // ──────────────────────── Room ────────────────────────────

    @Provides
    @Singleton
    fun provideEnergyDatabase(
        @ApplicationContext context: Context
    ): EnergyDatabase = Room.databaseBuilder(
        context,
        EnergyDatabase::class.java,
        "surya_shakti_db"
    ).build()

    @Provides
    @Singleton
    fun provideEnergyDao(database: EnergyDatabase): EnergyDao =
        database.energyDao()

    // ──────────────────────── Retrofit ────────────────────────

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_WEATHER_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideWeatherApiService(retrofit: Retrofit): WeatherApiService =
        retrofit.create(WeatherApiService::class.java)
}

