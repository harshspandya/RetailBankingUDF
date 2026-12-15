package com.ltm.retailbanking.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
  primary = NavyPrimary,
  onPrimary = NavyOnPrimary,
  primaryContainer = NavyContainer,
  onPrimaryContainer = NavyOnContainer,
  secondary = TealSecondary,
  onSecondary = TealOnSecondary,
  tertiary = GoldAccent,
  background = LightBackground,
  surface = LightSurface
)

private val DarkColors = darkColorScheme(
  primary = Color(0xFF8CC5EC),
  onPrimary = Color(0xFF003352),
  primaryContainer = Color(0xFF0F3D5E),
  onPrimaryContainer = Color(0xFFD0E4F5),
  secondary = Color(0xFF7BB8DF),
  onSecondary = Color(0xFF00344F),
  tertiary = GoldAccent,
  background = DarkBackground,
  surface = DarkSurface
)

@Composable
fun RetailBankingTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit
) {
  MaterialTheme(
    colorScheme = if (darkTheme) DarkColors else LightColors,
    content = content
  )
}