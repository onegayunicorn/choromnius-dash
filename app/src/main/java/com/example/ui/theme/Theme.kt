package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val HighDensityDarkColorScheme = darkColorScheme(
  primary = HighDensityDarkPrimary,
  onPrimary = HighDensityDarkOnPrimary,
  primaryContainer = HighDensityDarkPrimaryContainer,
  onPrimaryContainer = HighDensityDarkPrimary,
  secondary = QuantumViolet,
  onSecondary = Color.White,
  secondaryContainer = Color(0xFF3C096C),
  onSecondaryContainer = Color(0xFFE0AAFF),
  tertiary = QuantumCyan,
  onTertiary = Color.Black,
  tertiaryContainer = Color(0xFF004D40),
  onTertiaryContainer = QuantumCyan,
  background = HighDensityDarkBackground,
  onBackground = Color(0xFFE6E1E5),
  surface = HighDensityDarkSurface,
  onSurface = Color(0xFFE6E1E5),
  surfaceVariant = HighDensityDarkSurfaceVariant,
  onSurfaceVariant = Color(0xFFCAC4D0),
  outline = HighDensityDarkOutline
)

private val HighDensityLightColorScheme = lightColorScheme(
  primary = HighDensityPrimary,
  onPrimary = HighDensityOnPrimary,
  primaryContainer = HighDensityPrimaryContainer,
  onPrimaryContainer = HighDensityOnPrimaryContainer,
  secondary = HighDensitySecondary,
  onSecondary = Color.White,
  secondaryContainer = HighDensitySecondaryContainer,
  onSecondaryContainer = HighDensityOnSecondaryContainer,
  tertiary = HighDensityTertiary,
  background = HighDensityBackground,
  onBackground = HighDensityOnBackground,
  surface = HighDensitySurface,
  onSurface = HighDensityOnSurface,
  surfaceVariant = HighDensitySurfaceVariant,
  onSurfaceVariant = HighDensityOnSurfaceVariant,
  outline = HighDensityOutline
)

@Composable
fun ChoromniusTheme(
  darkTheme: Boolean = true,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) HighDensityDarkColorScheme else HighDensityLightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}


