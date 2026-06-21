package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

import androidx.compose.ui.graphics.Color

private val DarkColorScheme =
  darkColorScheme(
    primary = Color(0xFF818CF8), // Indigo 400
    onPrimary = Color(0xFF1E1B4B),
    secondary = Color(0xFF94A3B8), // Slate 400
    onSecondary = Color(0xFF0F172A),
    tertiary = Color(0xFFA5B4FC),
    background = Color(0xFF0F172A), // Slate 900
    onBackground = Color(0xFFF1F5F9),
    surface = Color(0xFF1E293B), // Slate 800
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = Color(0xFF334155),
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = Color(0xFF475569)
  )

private val LightColorScheme =
  lightColorScheme(
    primary = IndigoPrimary,
    onPrimary = Color.White,
    secondary = SlateTextMedium,
    onSecondary = Color.White,
    tertiary = Color(0xFF6366F1), // Indigo 500
    onTertiary = Color.White,
    background = SlateBackground,
    onBackground = SlateTextDark,
    surface = Color.White,
    onSurface = SlateTextDark,
    surfaceVariant = Color(0xFFF1F5F9), // Slate 100
    onSurfaceVariant = SlateTextMedium,
    outline = SlateBorder
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Set to false by default for the custom Professional Polish theme to be prominent
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
