package com.furmony.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val VioletScheme = darkColorScheme(
    primary = Color(0xFFC9A7FF),
    onPrimary = Color(0xFF281447),
    secondary = Color(0xFFE5C58A),
    onSecondary = Color(0xFF38290E),
    background = Color(0xFF100D18),
    onBackground = Color(0xFFF4EFFA),
    surface = Color(0xFF1A1524),
    onSurface = Color(0xFFF4EFFA),
    surfaceVariant = Color(0xFF292235),
    onSurfaceVariant = Color(0xFFD0C5DC)
)

@Composable
fun FurmonyTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = VioletScheme, content = content)
}
