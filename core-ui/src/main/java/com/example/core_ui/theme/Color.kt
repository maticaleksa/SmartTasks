package com.example.core_ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Brand Colors
val Yellow = Color(0xFFFFDE61)
val Red = Color(0xFFEF4B5E)
val Cream = Color(0xFFF6EFDE)
val Green = Color(0xFF05877A)

// Extended Palette
val White = Color(0xFFFFFFFF)
val Black = Color(0xFF000000)
val LightGray = Color(0xFFE0E0E0)
val Gray = Color(0xFF9E9E9E)
val DarkGray = Color(0xFF424242)

// Light Color Scheme
val LightColorScheme = lightColorScheme(
    primary = Red,
    onPrimary = White,
    primaryContainer = Yellow,
    onPrimaryContainer = White,

    secondary = Yellow,
    onSecondary = White,
    secondaryContainer = Cream,
    onSecondaryContainer = DarkGray,

    tertiary = Green,
    onTertiary = DarkGray,

    background = Yellow,
    onBackground = White,

    surface = White,
    onSurface = Black,
    surfaceVariant = Cream,
    onSurfaceVariant = DarkGray,

    error = Red,
    onError = White,
    errorContainer = Red.copy(alpha = 0.1f),
    onErrorContainer = Red,

    outline = LightGray.copy(alpha = 0.3f),
    outlineVariant = Gray
)

// Dark Color Scheme (optional, for future dark mode support)
val DarkColorScheme = darkColorScheme(
    primary = Red,
    onPrimary = White,
    primaryContainer = Yellow.copy(alpha = 0.3f),
    onPrimaryContainer = Yellow,

    secondary = Yellow,
    onSecondary = Black,
    secondaryContainer = Cream.copy(alpha = 0.2f),
    onSecondaryContainer = Cream,

    background = Color(0xFF1C1B1F),
    onBackground = White,

    surface = Color(0xFF1C1B1F),
    onSurface = White,
    surfaceVariant = Color(0xFF49454F),
    onSurfaceVariant = LightGray,

    error = Red,
    onError = White,

    outline = Gray,
    outlineVariant = DarkGray
)