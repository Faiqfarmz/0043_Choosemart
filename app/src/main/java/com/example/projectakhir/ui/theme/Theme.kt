
package com.example.projectakhir.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = NavyLight,
    onPrimary = SurfaceWhite,
    secondary = NavySecondary,
    onSecondary = SurfaceWhite,
    tertiary = NavyLight,
    onTertiary = SurfaceWhite,
    background = Color(0xFF101827),
    onBackground = SurfaceWhite,
    surface = Color(0xFF1B2638),
    onSurface = SurfaceWhite,
    error = ErrorRed
)

private val LightColorScheme = lightColorScheme(
    primary = NavyPrimary,
    onPrimary = SurfaceWhite,
    secondary = NavySecondary,
    onSecondary = SurfaceWhite,
    tertiary = NavyLight,
    onTertiary = SurfaceWhite,
    background = BackgroundLight,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    error = ErrorRed
)

@Composable
fun ProjectAkhirTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}