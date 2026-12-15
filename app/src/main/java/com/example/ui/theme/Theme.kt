package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme =
  darkColorScheme(
    primary = DarkEmeraldPrimary,
    onPrimary = DarkOnEmeraldPrimary,
    primaryContainer = DarkEmeraldContainer,
    onPrimaryContainer = DarkOnEmeraldContainer,
    secondary = DarkHoneySecondary,
    onSecondary = DarkOnHoneySecondary,
    secondaryContainer = DarkHoneyContainer,
    onSecondaryContainer = DarkOnHoneyContainer,
    tertiary = DarkSkyTertiary,
    onTertiary = DarkOnSkyTertiary,
    tertiaryContainer = DarkSkyContainer,
    onTertiaryContainer = DarkOnSkyContainer,
    background = NightBackground,
    onBackground = OnNightBackground,
    surface = NightSurface,
    onSurface = OnNightBackground,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = OnNightSurfaceVariant,
    outline = NightOutline,
  )

private val LightColorScheme =
  lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = OnEmeraldPrimary,
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = OnEmeraldContainer,
    secondary = HoneySecondary,
    onSecondary = OnHoneySecondary,
    secondaryContainer = HoneyContainer,
    onSecondaryContainer = OnHoneyContainer,
    tertiary = SkyTertiary,
    onTertiary = OnSkyTertiary,
    tertiaryContainer = SkyContainer,
    onTertiaryContainer = OnSkyContainer,
    background = CreamBackground,
    onBackground = OnCreamBackground,
    surface = WarmSurface,
    onSurface = OnCreamBackground,
    surfaceVariant = SandSurfaceVariant,
    onSurfaceVariant = OnSandSurfaceVariant,
    outline = WarmOutline,
  )

val JuzAmmaShapes =
  Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp),
  )

@Composable
fun JuzAmmaTheme(
  darkTheme: Boolean = false,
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

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    shapes = JuzAmmaShapes,
    content = content,
  )
}
