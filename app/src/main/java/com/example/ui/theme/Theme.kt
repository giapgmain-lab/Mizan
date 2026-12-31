package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.i18n.AppLanguage
import com.example.i18n.LocalAppLanguage

val MizanShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

private fun lightSchemeFor(
    primary: Color,
    primaryContainer: Color,
    onPrimaryContainer: Color,
    secondary: Color,
    secondaryContainer: Color
): ColorScheme = lightColorScheme(
    primary = primary,
    onPrimary = Color.White,
    primaryContainer = primaryContainer,
    onPrimaryContainer = onPrimaryContainer,
    secondary = secondary,
    onSecondary = Color.White,
    secondaryContainer = secondaryContainer,
    onSecondaryContainer = DeepSlate,
    tertiary = MutedGold,
    onTertiary = Color.White,
    tertiaryContainer = MutedGoldContainer,
    onTertiaryContainer = OnMutedGoldContainer,
    background = WarmOffWhite,
    onBackground = DeepSlate,
    surface = WarmOffWhite,
    onSurface = DeepSlate,
    surfaceVariant = WarmSurfaceVariant,
    onSurfaceVariant = MutedSlate,
    surfaceContainerLowest = WarmSurface,
    surfaceContainerLow = WarmSurface,
    surfaceContainer = WarmSurfaceContainer,
    surfaceContainerHigh = WarmSurfaceContainerHigh,
    surfaceContainerHighest = WarmSurfaceVariant,
    outline = SoftOutline,
    outlineVariant = SoftOutlineVariant,
    error = SoftError,
    onError = Color.White,
    errorContainer = SoftErrorContainer,
    onErrorContainer = OnSoftErrorContainer
)

private fun darkSchemeFor(primary: Color, primaryContainer: Color): ColorScheme = darkColorScheme(
    primary = primary,
    onPrimary = Color(0xFF0E1D16),
    primaryContainer = primaryContainer,
    onPrimaryContainer = DarkOnSurface,
    secondary = SageSecondary,
    onSecondary = Color.White,
    secondaryContainer = DarkSurfaceVariant,
    onSecondaryContainer = DarkOnSurface,
    tertiary = MutedGold,
    onTertiary = Color(0xFF281D04),
    tertiaryContainer = Color(0xFF4F3B12),
    onTertiaryContainer = MutedGoldContainer,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkBackground,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainerLowest = DarkBackground,
    surfaceContainerLow = DarkSurface,
    surfaceContainer = DarkSurface,
    surfaceContainerHigh = DarkSurfaceVariant,
    surfaceContainerHighest = DarkSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkSurfaceVariant,
    error = Color(0xFFE19E96),
    onError = Color(0xFF441914)
)

@Composable
fun MizanTheme(
    themeId: String = "sage",
    darkTheme: Boolean = isSystemInDarkTheme(),
    language: AppLanguage = LocalAppLanguage.current,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        when (themeId) {
            "sand" -> darkSchemeFor(Color(0xFFD5B190), Color(0xFF4B3726))
            "slate" -> darkSchemeFor(Color(0xFF9AC0D4), Color(0xFF233B49))
            "amber" -> darkSchemeFor(Color(0xFFCFC689), Color(0xFF3E3A1E))
            else -> darkSchemeFor(Color(0xFF8FBFA8), Color(0xFF254135))
        }
    } else {
        when (themeId) {
            "sand" -> lightSchemeFor(SandPrimary, SandPrimaryContainer, OnSandPrimaryContainer, SandSecondary, SandSecondaryContainer)
            "slate" -> lightSchemeFor(SlatePrimary, SlatePrimaryContainer, OnSlatePrimaryContainer, SlateSecondary, SlateSecondaryContainer)
            "amber" -> lightSchemeFor(AmberPrimary, AmberPrimaryContainer, OnAmberPrimaryContainer, AmberSecondary, AmberSecondaryContainer)
            else -> lightSchemeFor(SagePrimary, SagePrimaryContainer, OnSagePrimaryContainer, SageSecondary, SageSecondaryContainer)
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typographyForLanguage(language),
        shapes = MizanShapes,
        content = content
    )
}
