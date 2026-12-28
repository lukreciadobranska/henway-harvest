package com.bilqoho9.mumfiv.core.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val HarvestColorScheme = lightColorScheme(
    primary = Sage,
    onPrimary = Cream,
    primaryContainer = SageDeep,
    onPrimaryContainer = Cream,
    secondary = Terracotta,
    onSecondary = Cream,
    secondaryContainer = TerracottaDeep,
    onSecondaryContainer = Cream,
    tertiary = WheatGold,
    onTertiary = Barnwood,
    background = Cream,
    onBackground = TextPrimary,
    surface = Burlap,
    onSurface = TextPrimary,
    surfaceVariant = Linen,
    onSurfaceVariant = TextSecondary,
    outline = Hemp,
    outlineVariant = HempDeep,
    error = TerracottaDeep,
    onError = Cream,
    scrim = Loam
)

private val HarvestShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HarvestColorScheme,
        typography = HarvestTypography,
        shapes = HarvestShapes,
        content = content
    )
}
