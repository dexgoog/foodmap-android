package ru.foodmap.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import ru.foodmap.app.data.Level

private val LightColors = lightColorScheme(
    primary = Color(0xFF2E7D32),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFC8E6C9),
    onPrimaryContainer = Color(0xFF0B3D0F),
    secondary = Color(0xFF52634F),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD5E8D0),
    onSecondaryContainer = Color(0xFF101F10),
    background = Color(0xFFF7FAF5),
    onBackground = Color(0xFF191D17),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF191D17),
    surfaceVariant = Color(0xFFE3ECE0),
    onSurfaceVariant = Color(0xFF424940),
    outline = Color(0xFF72796F),
    outlineVariant = Color(0xFFC2C9BD),
    error = Color(0xFFBA1A1A)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8BD88E),
    onPrimary = Color(0xFF00390A),
    primaryContainer = Color(0xFF14521A),
    onPrimaryContainer = Color(0xFFC8E6C9),
    secondary = Color(0xFFB9CCB5),
    onSecondary = Color(0xFF253423),
    secondaryContainer = Color(0xFF3B4B39),
    onSecondaryContainer = Color(0xFFD5E8D0),
    background = Color(0xFF101510),
    onBackground = Color(0xFFE1E5DC),
    surface = Color(0xFF151A14),
    onSurface = Color(0xFFE1E5DC),
    surfaceVariant = Color(0xFF2A3229),
    onSurfaceVariant = Color(0xFFC2C9BD),
    outline = Color(0xFF8C9388),
    outlineVariant = Color(0xFF424940),
    error = Color(0xFFFFB4AB)
)

@Composable
fun FoodmapTheme(content: @Composable () -> Unit) {
    val dark = isSystemInDarkTheme()
    MaterialTheme(
        colorScheme = if (dark) DarkColors else LightColors,
        content = content
    )
}

data class LevelStyle(val fg: Color, val bg: Color, val emoji: String, val verdict: String)

@Composable
fun levelStyle(level: Level): LevelStyle {
    val dark = isSystemInDarkTheme()
    return when (level) {
        Level.LOW -> LevelStyle(
            fg = if (dark) Color(0xFFA5D6A7) else Color(0xFF1B5E20),
            bg = if (dark) Color(0xFF17381A) else Color(0xFFDCF2DC),
            emoji = "✅",
            verdict = "Мало FODMAP — подходит в обычной порции"
        )
        Level.MODERATE -> LevelStyle(
            fg = if (dark) Color(0xFFFFCC80) else Color(0xFF9A4A00),
            bg = if (dark) Color(0xFF3E2A10) else Color(0xFFFDECD2),
            emoji = "⚠️",
            verdict = "Умеренно — зависит от порции"
        )
        Level.HIGH -> LevelStyle(
            fg = if (dark) Color(0xFFF2B8B5) else Color(0xFFB3261E),
            bg = if (dark) Color(0xFF3F1A18) else Color(0xFFFCE1DE),
            emoji = "⛔",
            verdict = "Много FODMAP — лучше исключить"
        )
    }
}
