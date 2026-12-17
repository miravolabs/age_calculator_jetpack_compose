package com.miravolabs.agecalculator.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
private val AppColorScheme = darkColorScheme(
    primary = AccentOrange,
    onPrimary = TealLight,
    secondary = PrimaryBlue,
    onSecondary = TealLight,
    background = DarkSlate,
    onBackground = TealLight,
    surface = DarkSlate,
    onSurface = TealLight,
    surfaceContainer = TealDark,
    onSecondaryContainer = TealLight
)

@Composable
fun AgeCalculatorTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}