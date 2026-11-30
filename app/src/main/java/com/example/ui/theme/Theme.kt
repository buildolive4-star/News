package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.model.ThemeMode

private val AiNewsLightColorScheme = lightColorScheme(
    primary = BrandCobaltBlue,
    onPrimary = PureWhite,
    primaryContainer = SoftBlueChipBg,
    onPrimaryContainer = SoftBlueChipText,
    secondary = BrandBreakingRed,
    onSecondary = PureWhite,
    secondaryContainer = Color(0xFFFFE5E5),
    onSecondaryContainer = Color(0xFF8A0B0B),
    tertiary = BrandBrightBlue,
    onTertiary = PureWhite,
    tertiaryContainer = SoftBlueChipBg,
    onTertiaryContainer = BrandDeepNavy,
    background = PureWhite,
    onBackground = TextDarkInk,
    surface = PureWhite,
    onSurface = TextDarkInk,
    surfaceVariant = CardContainerGray,
    onSurfaceVariant = TextMutedGray,
    outline = BorderLightGray,
    outlineVariant = BorderLightGray,
    error = BrandBreakingRed,
    onError = PureWhite
)

private val AiNewsDarkColorScheme = darkColorScheme(
    primary = LuminousBlue,
    onPrimary = BrandDeepNavy,
    primaryContainer = ElevatedDark,
    onPrimaryContainer = IvoryText,
    secondary = LuminousRed,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF4C1111),
    onSecondaryContainer = Color(0xFFFFD6D6),
    tertiary = LuminousBlue,
    onTertiary = BrandDeepNavy,
    tertiaryContainer = ElevatedDark,
    onTertiaryContainer = IvoryText,
    background = MidnightBg,
    onBackground = IvoryText,
    surface = ObsidianSurface,
    onSurface = IvoryText,
    surfaceVariant = ElevatedDark,
    onSurfaceVariant = CoolGrayText,
    outline = BorderDark,
    outlineVariant = BorderDark,
    error = LuminousRed,
    onError = Color.White
)

val PulseShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun PulseWireTheme(
    themeMode: ThemeMode = ThemeMode.LIGHT,
    content: @Composable () -> Unit
) {
    val useDarkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    MaterialTheme(
        colorScheme = if (useDarkTheme) AiNewsDarkColorScheme else AiNewsLightColorScheme,
        typography = PulseWireTypography,
        shapes = PulseShapes,
        content = content
    )
}
