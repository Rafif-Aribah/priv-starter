package com.example.priv_starter.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext


@Composable
fun PrivstarterTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = lightColorScheme(
        primary = Sage600,
        onPrimary = Sage50,
        primaryContainer = Sage200,
        onPrimaryContainer = Sage900,
        secondary = Sage500,
        onSecondary = Sage50,
        secondaryContainer = Sage100,
        onSecondaryContainer = Sage800,
        tertiary = Sage400,
        onTertiary = Sage950,
        tertiaryContainer = Sage200,
        onTertiaryContainer = Sage800,
        background = Sage50,
        onBackground = Sage900,
        surface = Sage50,
        onSurface = Sage900,
        surfaceVariant = Sage100,
        onSurfaceVariant = Sage700,
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Sage50,
        surfaceContainer = Sage100,
        surfaceContainerHigh = Sage200,
        surfaceContainerHighest = Sage300,
        outline = Sage400,
        outlineVariant = Sage200,
        error = Color(0xFFB3261E),
        onError = Color.White,
        errorContainer = Color(0xFFF9DEDC),
        onErrorContainer = Color(0xFF410E0B)
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}