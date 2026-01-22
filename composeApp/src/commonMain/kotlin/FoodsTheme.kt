package ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/* ===== McDonald's Brand Colors ===== */

val McdRed = Color(0xFFDA291C)        // McDonald's Red
val McdYellow = Color(0xFFFFBC0D)     // McDonald's Yellow
val McdDarkRed = Color(0xFFB71C1C)

val McdBlack = Color(0xFF121212)
val McdDarkGray = Color(0xFF1E1E1E)
val McdWhite = Color(0xFFFFFFFF)

/* ===== Light Color Scheme ===== */

private val LightColorScheme = lightColorScheme(
    primary = McdRed,
    onPrimary = McdWhite,

    secondary = McdYellow,
    onSecondary = McdBlack,

    background = McdWhite,
    onBackground = McdBlack,

    surface = McdWhite,
    onSurface = McdBlack,

    error = Color(0xFFB00020),
    onError = McdWhite
)

/* ===== Dark Color Scheme ===== */

private val DarkColorScheme = darkColorScheme(
    primary = McdYellow,
    onPrimary = McdBlack,

    secondary = McdRed,
    onSecondary = McdWhite,

    background = McdBlack,
    onBackground = McdWhite,

    surface = McdDarkGray,
    onSurface = McdWhite,

    error = Color(0xFFCF6679),
    onError = McdBlack
)

/* ===== FoodsApp Theme ===== */

@Composable
fun FoodsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}
