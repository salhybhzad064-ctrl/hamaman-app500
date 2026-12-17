package com.hamaman.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Blue40 = Color(0xFF1565C0)
val Blue80 = Color(0xFF90CAF9)
val Teal40 = Color(0xFF00897B)
val Teal80 = Color(0xFF80CBC4)

private val LightColors = lightColorScheme(
    primary = Blue40,
    secondary = Teal40
)

private val DarkColors = darkColorScheme(
    primary = Blue80,
    secondary = Teal80
)

@Composable
fun HamAmanTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}
