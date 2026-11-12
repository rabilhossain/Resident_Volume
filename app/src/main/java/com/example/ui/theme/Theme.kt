package com.example.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val MonochromeColorScheme = darkColorScheme(
    primary = Color(0xFFFFFFFF),
    onPrimary = Color(0xFF000000),
    primaryContainer = Color(0xFF2A2A2A),
    onPrimaryContainer = Color(0xFFFFFFFF),
    secondary = Color(0xFFCCCCCC),
    onSecondary = Color(0xFF000000),
    secondaryContainer = Color(0xFF222222),
    onSecondaryContainer = Color(0xFFE0E0E0),
    tertiary = Color(0xFFAAAAAA),
    onTertiary = Color(0xFF000000),
    tertiaryContainer = Color(0xFF2E2E2E),
    onTertiaryContainer = Color(0xFFCCCCCC),
    background = Color(0xFF000000),
    onBackground = Color(0xFFFFFFFF),
    surface = Color(0xFF0D0D0D),
    onSurface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFF1E1E1E),
    onSurfaceVariant = Color(0xFFB0B0B0),
    outline = Color(0xFF333333)
)

val CozyAmberColorScheme = darkColorScheme(
    primary = Color(0xFFFF9E3B),
    onPrimary = Color(0xFF452200),
    primaryContainer = Color(0xFF5E2E00),
    onPrimaryContainer = Color(0xFFFFDDB8),
    secondary = Color(0xFFB3A5E6),
    onSecondary = Color(0xFF22174C),
    secondaryContainer = Color(0xFF382D64),
    onSecondaryContainer = Color(0xFFE6DEFF),
    tertiary = Color(0xFFFF7B98),
    onTertiary = Color(0xFF5D0022),
    background = Color(0xFF130E24),
    onBackground = Color(0xFFE7E0EB),
    surface = Color(0xFF1B1430),
    onSurface = Color(0xFFE7E0EB),
    surfaceVariant = Color(0xFF2B2147),
    onSurfaceVariant = Color(0xFFCDC2DB),
    outline = Color(0xFF4B3D6E)
)

val CyberpunkColorScheme = darkColorScheme(
    primary = Color(0xFF00F0FF),
    onPrimary = Color(0xFF00363A),
    primaryContainer = Color(0xFF004D54),
    onPrimaryContainer = Color(0xFF70F5FF),
    secondary = Color(0xFFFF0055),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFF4D0019),
    onSecondaryContainer = Color(0xFFFFB2C5),
    tertiary = Color(0xFFFFEE00),
    onTertiary = Color(0xFF363200),
    background = Color(0xFF070A12),
    onBackground = Color(0xFFEDF1FF),
    surface = Color(0xFF0E1322),
    onSurface = Color(0xFFEDF1FF),
    surfaceVariant = Color(0xFF172038),
    onSurfaceVariant = Color(0xFFB8C4E6),
    outline = Color(0xFF00F0FF).copy(alpha = 0.4f)
)

val GameBoyColorScheme = darkColorScheme(
    primary = Color(0xFF9BBC0F),
    onPrimary = Color(0xFF081808),
    primaryContainer = Color(0xFF306230),
    onPrimaryContainer = Color(0xFF9BBC0F),
    secondary = Color(0xFF8BAC0F),
    onSecondary = Color(0xFF081808),
    secondaryContainer = Color(0xFF1E401E),
    onSecondaryContainer = Color(0xFF8BAC0F),
    tertiary = Color(0xFF8BAC0F),
    onTertiary = Color(0xFF081808),
    background = Color(0xFF081808),
    onBackground = Color(0xFF9BBC0F),
    surface = Color(0xFF0F260F),
    onSurface = Color(0xFF9BBC0F),
    surfaceVariant = Color(0xFF1E401E),
    onSurfaceVariant = Color(0xFF8BAC0F),
    outline = Color(0xFF306230)
)

fun getColorSchemeFor(theme: AppThemeMode): ColorScheme = when (theme) {
    AppThemeMode.MONOCHROME -> MonochromeColorScheme
    AppThemeMode.COZY_AMBER -> CozyAmberColorScheme
    AppThemeMode.CYBERPUNK -> CyberpunkColorScheme
    AppThemeMode.GAMEBOY -> GameBoyColorScheme
}

@Composable
fun MyApplicationTheme(
    themeMode: AppThemeMode = AppThemeMode.MONOCHROME,
    content: @Composable () -> Unit
) {
    val colorScheme = getColorSchemeFor(themeMode)
    MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
