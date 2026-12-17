package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val AlloLightColorScheme = lightColorScheme(
    primary = BordeauxPrimary,
    onPrimary = CreamCard,
    primaryContainer = BordeauxSoftTint,
    onPrimaryContainer = BordeauxDeep,
    secondary = SageSecondary,
    onSecondary = CreamCard,
    secondaryContainer = SageSoftTint,
    onSecondaryContainer = SageDeep,
    tertiary = GoldTertiary,
    onTertiary = EspressoInk,
    tertiaryContainer = GoldSoftTint,
    onTertiaryContainer = ColorTokens.GoldDeepText,
    background = CreamBackground,
    onBackground = EspressoInk,
    surface = CreamCard,
    onSurface = EspressoInk,
    surfaceVariant = WarmSand,
    onSurfaceVariant = WarmCharcoal,
    outline = WarmOutline,
    error = ErrorCrimson,
    onError = CreamCard
)

private val AlloDarkColorScheme = darkColorScheme(
    primary = BordeauxDarkPrimary,
    onPrimary = BordeauxDeep,
    primaryContainer = BordeauxDarkContainer,
    onPrimaryContainer = BordeauxSoftTint,
    secondary = SageDarkSecondary,
    onSecondary = SageDarkContainer,
    secondaryContainer = SageDarkContainer,
    onSecondaryContainer = SageSoftTint,
    tertiary = GoldDarkTertiary,
    onTertiary = EspressoInk,
    tertiaryContainer = GoldDarkContainer,
    onTertiaryContainer = GoldCrest,
    background = DarkSurface,
    onBackground = DarkCreamText,
    surface = DarkCard,
    onSurface = DarkCreamText,
    surfaceVariant = DarkContainer,
    onSurfaceVariant = DarkMutedText,
    outline = DarkOutline,
    error = BordeauxDarkPrimary,
    onError = BordeauxDeep
)

private object ColorTokens {
    val GoldDeepText = androidx.compose.ui.graphics.Color(0xFF6E501C)
}

val AlloShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun AlloTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AlloDarkColorScheme else AlloLightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AlloTypography,
        shapes = AlloShapes,
        content = content
    )
}
