package com.example.mimicavp.ui.theme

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

// Colores inspirados en banderas de Venezuela y Perú
// Venezuela: amarillo, azul, rojo  |  Perú: rojo y blanco
val VpYellow   = Color(0xFFFFD600)
val VpRed      = Color(0xFFD32F2F)
val VpBlue     = Color(0xFF1565C0)
val VpGreen    = Color(0xFF2E7D32)
val VpRedDark  = Color(0xFFB71C1C)

private val LightColors = lightColorScheme(
    primary        = VpBlue,
    onPrimary      = Color.White,
    primaryContainer    = Color(0xFFBBDEFB),
    onPrimaryContainer  = Color(0xFF0D47A1),
    secondary      = VpRed,
    onSecondary    = Color.White,
    secondaryContainer  = Color(0xFFFFCDD2),
    onSecondaryContainer= Color(0xFFB71C1C),
    tertiary       = VpYellow,
    onTertiary     = Color(0xFF212121),
    background     = Color(0xFFF8F9FA),
    surface        = Color.White,
    error          = Color(0xFFB00020),
)

private val DarkColors = darkColorScheme(
    primary        = Color(0xFF90CAF9),
    onPrimary      = Color(0xFF0D47A1),
    primaryContainer    = VpBlue,
    onPrimaryContainer  = Color.White,
    secondary      = Color(0xFFEF9A9A),
    onSecondary    = Color(0xFFB71C1C),
    secondaryContainer  = VpRedDark,
    onSecondaryContainer= Color.White,
    tertiary       = VpYellow,
    onTertiary     = Color(0xFF212121),
    background     = Color(0xFF121212),
    surface        = Color(0xFF1E1E1E),
    error          = Color(0xFFCF6679),
)

@Composable
fun MimicaVPTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // Dynamic Color disponible en Android 12+
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val ctx = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        }
        darkTheme -> DarkColors
        else      -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = androidx.compose.material3.Typography(),
        content     = content
    )
}
