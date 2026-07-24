package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val QuantumDarkColorScheme = darkColorScheme(
  primary = QuantumCyan,
  onPrimary = Color.Black,
  primaryContainer = Color(0xFF00363A),
  onPrimaryContainer = QuantumCyan,
  secondary = QuantumViolet,
  onSecondary = Color.White,
  secondaryContainer = Color(0xFF3C096C),
  onSecondaryContainer = Color(0xFFE0AAFF),
  tertiary = QuantumEmerald,
  onTertiary = Color.Black,
  tertiaryContainer = Color(0xFF004D40),
  onTertiaryContainer = QuantumEmerald,
  background = QuantumVoidDark,
  onBackground = OnQuantumDark,
  surface = QuantumSurfaceDark,
  onSurface = OnQuantumDark,
  surfaceVariant = QuantumSurfaceVariantDark,
  onSurfaceVariant = OnQuantumSecondaryDark,
  outline = QuantumBorderDark
)

private val QuantumLightColorScheme = lightColorScheme(
  primary = Color(0xFF006978),
  onPrimary = Color.White,
  primaryContainer = Color(0xFFE0F7FA),
  secondary = Color(0xFF7B1FA2),
  onSecondary = Color.White,
  secondaryContainer = Color(0xFFF3E5F5),
  tertiary = Color(0xFF00796B),
  background = Color(0xFFF8FAFC),
  onBackground = Color(0xFF0F172A),
  surface = Color(0xFFFFFFFF),
  onSurface = Color(0xFF0F172A),
  surfaceVariant = Color(0xFFF1F5F9),
  onSurfaceVariant = Color(0xFF475569),
  outline = Color(0xFFCBD5E1)
)

@Composable
fun ChoromniusTheme(
  darkTheme: Boolean = true, // Default to dark sovereign cyber theme for Choromnius
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) QuantumDarkColorScheme else QuantumLightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}

