package com.prakriti.sahayak.presentation.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF6B8E23),
    onPrimary = Color.White,
    primaryContainer = Color(0xFF9ACD32),
    onPrimaryContainer = Color(0xFF1A1C00),
    secondary = Color(0xFF8B4513),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD2691E),
    onSecondaryContainer = Color(0xFF2B1700),
    tertiary = Color(0xFF4682B4),
    onTertiary = Color.White,
    error = Color(0xFFBA1A1A),
    onError = Color.White,
    background = Color(0xFFFFFBFE),
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFFFFBFE),
    onSurface = Color(0xFF1C1B1F)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF9ACD32),
    onPrimary = Color(0xFF2B3300),
    primaryContainer = Color(0xFF6B8E23),
    onPrimaryContainer = Color(0xFFE0F0B0),
    secondary = Color(0xFFD2691E),
    onSecondary = Color(0xFF442B00),
    secondaryContainer = Color(0xFF8B4513),
    onSecondaryContainer = Color(0xFFFFDDB3),
    tertiary = Color(0xFF87CEEB),
    onTertiary = Color(0xFF003544),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    background = Color(0xFF1C1B1F),
    onBackground = Color(0xFFE6E1E5),
    surface = Color(0xFF1C1B1F),
    onSurface = Color(0xFFE6E1E5)
)

@Composable
fun PrakritiSahayakTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
