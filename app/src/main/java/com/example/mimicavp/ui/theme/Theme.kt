package com.example.mimicavp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val BrandPurple = Color(0xFF5146E5)
private val BrandPurpleDark = Color(0xFFB9B3FF)
private val BrandMint = Color(0xFF00A884)
private val BrandMintDark = Color(0xFF70E4C3)
private val LightColors = lightColorScheme(
    primary = BrandPurple, onPrimary = Color.White, primaryContainer = Color(0xFFE5E2FF),
    onPrimaryContainer = Color(0xFF21186D), secondary = BrandMint, onSecondary = Color.White,
    secondaryContainer = Color(0xFFD0F8EA), onSecondaryContainer = Color(0xFF003B2D),
    tertiary = Color(0xFFFFB547), background = Color(0xFFF7F7FC), surface = Color.White,
    surfaceVariant = Color(0xFFEFEEF7), onSurface = Color(0xFF191927),
    onSurfaceVariant = Color(0xFF5F5D70), error = Color(0xFFBA1A1A))
private val DarkColors = darkColorScheme(
    primary = BrandPurpleDark, onPrimary = Color(0xFF2A217A), primaryContainer = Color(0xFF39318D),
    onPrimaryContainer = Color(0xFFE5E2FF), secondary = BrandMintDark, onSecondary = Color(0xFF003B2D),
    secondaryContainer = Color(0xFF00513D), onSecondaryContainer = Color(0xFFD0F8EA),
    tertiary = Color(0xFFFFCF85), background = Color(0xFF11111A), surface = Color(0xFF191923),
    surfaceVariant = Color(0xFF292936), onSurface = Color(0xFFE7E5F0),
    onSurfaceVariant = Color(0xFFC5C2D3), error = Color(0xFFFFB4AB))
private val MimicaShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp), small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp), large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp))
@Composable
fun MimicaVPTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = androidx.compose.material3.Typography(), shapes = MimicaShapes, content = content)
}