// File: app/src/main/java/com/example/suryashakti/solarmonitor/ui/theme/Theme.kt

package com.suryashakti.solarmonitor.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.material3.Typography

// ── Surya-Shakti Yellow Palette ────────────────────────────────
val SolarYellow = Color(0xFFFFB300)
val DarkGrey = Color(0xFF1A1A1A)
val LightGrey = Color(0xFFF5F5F5)

private val DarkColors = darkColorScheme(
    primary = SolarYellow,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF332500),
    onPrimaryContainer = SolarYellow,
    secondary = Color.White,
    onSecondary = Color.Black,
    background = Color.Black,
    surface = DarkGrey,
    onSurface = Color.White,
    surfaceVariant = Color(0xFF262626),
    onSurfaceVariant = Color.Gray
)

private val LightColors = lightColorScheme(
    primary = SolarYellow,
    onPrimary = Color.Black,
    secondary = Color.Black,
    onSecondary = Color.White,
    background = Color.White,
    surface = LightGrey,
    onSurface = Color.Black
)

@Composable
fun SuryaShaktiTheme(
    darkTheme: Boolean = true, // Force dark theme to match screenshot
    dynamicColor: Boolean = false, // Disable dynamic color for consistent branding
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Black.toArgb()
            window.navigationBarColor = Color.Black.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}
