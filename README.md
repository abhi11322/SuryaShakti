# ☀️ Surya-Shakti: Solar Energy Monitor

Surya-Shakti is a modern, data-driven Android application designed to help users monitor their solar energy generation and consumption. It provides real-time insights, detailed analytics, and smart suggestions to optimize energy usage and maximize savings.

## 🚀 Features

- **Real-time Monitoring**: A central circular gauge displays your current solar power independence at a glance.
- **Prosumer Tracking**: Automatically identifies if you are a "Prosumer" (generating more than you consume) or a "Consumer".
- **Daily Metrics**: Track solar generation, grid consumption, and net savings in real-time.
- **30-Day Analytics**: Visualize your energy trends with a 30-day overview of generation vs. consumption.
- **Smart Suggestions**: Receive actionable tips based on current weather conditions and usage patterns.
- **Daily Alerts**: Automated background tasks provide daily weather forecasts and energy optimization tips.
- **Modern UI**: A sleek, high-contrast dark mode interface with a vibrant "Solar Yellow" theme.

## 🛠️ Tech Stack

- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) for a modern, reactive UI.
- **Architecture**: MVVM (Model-View-ViewModel) with Clean Architecture principles.
- **Dependency Injection**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android) for robust DI.
- **Database**: [Room](https://developer.android.com/training/data-storage/room) for local energy data persistence.
- **Networking**: [Retrofit](https://square.github.io/retrofit/) & [Gson](https://github.com/google/gson) for weather API integration.
- **Background Tasks**: [WorkManager](https://developer.android.com/topic/libraries/architecture/workmanager) for daily notification scheduling.
- **Icons**: Extended Material Icons for enhanced visual representation.

## 📸 Screenshots

| Home Screen | Analytics | Smart Suggestions |
|---|---|---|
| ![Home](https://via.placeholder.com/200x400?text=Home+Screen) | ![Analytics](https://via.placeholder.com/200x400?text=Analytics) | ![Suggestions](https://via.placeholder.com/200x400?text=Suggestions) |

## ⚙️ Setup Instructions

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/SuryaShakti.git
   ```

2. **Open in Android Studio**:
   Open the project in Android Studio (Ladybug or newer recommended).

3. **Configure API Key**:
   Surya-Shakti uses the OpenWeatherMap API for weather insights.
   - Obtain a free API key from [OpenWeatherMap](https://openweathermap.org/api).
   - Add your key to `app/build.gradle.kts`:
     ```kotlin
     buildConfigField("String", "WEATHER_API_KEY", "\"YOUR_API_KEY_HERE\"")
     ```

4. **Build and Run**:
   Sync Gradle and run the app on an emulator or physical device.

## 🗺️ Project Structure

```
com.example.suryashakti.solarmonitor
├── data
│   ├── local      # Room DB, Entities, DAOs
│   ├── remote     # API Services, DTOs
│   └── repository # Repository implementation
├── di             # Hilt Dependency Injection modules
├── ui
│   ├── components # Reusable UI widgets
│   ├── screens    # Dashboard, Analytics, Suggestions
│   └── theme      # Color, Typography, Theme setup
├── viewmodel      # ViewModel logic & UI State
└── worker         # WorkManager background tasks
```

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---
*Developed with ☀️ for a greener future.*
