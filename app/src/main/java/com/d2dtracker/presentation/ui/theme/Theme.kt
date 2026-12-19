package com.d2dtracker.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Enterprise palette: deep indigo primary, emerald secondary, amber tertiary
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1A237E),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE3E6FF),
    onPrimaryContainer = Color(0xFF1A237E),
    secondary = Color(0xFF00695C),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCDEDE7),
    onSecondaryContainer = Color(0xFF00695C),
    tertiary = Color(0xFFE65100),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFE0C2),
    onTertiaryContainer = Color(0xFFE65100),
    background = Color(0xFFF4F6FB),
    onBackground = Color(0xFF1B1D29),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1B1D29),
    surfaceVariant = Color(0xFFE6E8F2),
    onSurfaceVariant = Color(0xFF45464F),
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF9FA8FF),
    onPrimary = Color(0xFF1A237E),
    primaryContainer = Color(0xFF2D3480),
    onPrimaryContainer = Color(0xFFE3E6FF),
    secondary = Color(0xFF4DB6AC),
    onSecondary = Color(0xFF00352E),
    secondaryContainer = Color(0xFF00504A),
    onSecondaryContainer = Color(0xFFCDEDE7),
    tertiary = Color(0xFFFFB074),
    onTertiary = Color(0xFF4A2300),
    tertiaryContainer = Color(0xFF6A3400),
    onTertiaryContainer = Color(0xFFFFE0C2),
    background = Color(0xFF12131C),
    onBackground = Color(0xFFE4E2E6),
    surface = Color(0xFF1C1E2A),
    onSurface = Color(0xFFE4E2E6),
    surfaceVariant = Color(0xFF2A2C3A),
    onSurfaceVariant = Color(0xFFC6C6D0),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

/** Gradient colors used for the dashboard hero header. */
val EnterpriseGradientStart = Color(0xFF1A237E)
val EnterpriseGradientEnd = Color(0xFF283593)
val DarkGradientStart = Color(0xFF0B0D17)
val DarkGradientEnd = Color(0xFF1C1E2A)

val IncomeColor = Color(0xFF2E7D32)
val ExpenseColor = Color(0xFFC62828)

@Composable
fun D2DTrackerTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    
    MaterialTheme(
        colorScheme = colorScheme,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}

