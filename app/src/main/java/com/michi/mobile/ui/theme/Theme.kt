package com.michi.mobile.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = MichiGreen,
    secondary = MichiAmber,
    tertiary = MichiPink,
    background = MichiCream,
    surface = MichiSurface,
    surfaceVariant = MichiGreenTint,
    outline = MichiBorder,
    onBackground = MichiDarkText,
    onSurface = MichiDarkText,
    onSurfaceVariant = MichiMutedText,
    error = MichiError,
)

private val DarkColorScheme = darkColorScheme(
    primary = MichiLime,
    onPrimary = MichiDarkText,
    secondary = MichiAmber,
    tertiary = MichiPink,
    background = Color(0xFF121412),
    surface = Color(0xFF1A1D1A),
    surfaceVariant = Color(0xFF2B302B),
    outline = Color(0xFF454B45),
    onBackground = Color(0xFFEDEBE4),
    onSurface = Color(0xFFEDEBE4),
    onSurfaceVariant = Color(0xFFB5B2A8),
    error = MichiError,
)

@Composable
fun MichiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
