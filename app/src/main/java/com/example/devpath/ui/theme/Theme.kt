package com.example.devpath.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.core.graphics.ColorUtils

/**
 * A "tonal palette": one hue + saturation, at any lightness we ask for.
 * tone(0.1f) is very dark, tone(0.95f) is almost white.
 */
private class TonalPalette(private val hue: Float, private val saturation: Float) {
    fun tone(lightness: Float): Color = Color.hsl(hue, saturation, lightness)
}

/** Builds a complete Material 3 colour scheme from a single brand colour. */
private fun brandColorScheme(brand: Color, dark: Boolean): ColorScheme {
    val hsl = FloatArray(3)
    ColorUtils.colorToHSL(brand.toArgb(), hsl)
    val hue = hsl[0]
    val sat = hsl[1]

    val primary = TonalPalette(hue, sat)
    val secondary = TonalPalette(hue, sat * 0.35f)
    val tertiary = TonalPalette((hue + 60f) % 360f, sat * 0.6f)
    val neutral = TonalPalette(hue, (sat * 0.08f).coerceAtMost(0.08f))
    val neutralVariant = TonalPalette(hue, (sat * 0.16f).coerceAtMost(0.16f))
    val error = TonalPalette(4f, 0.7f)

    return if (!dark) {
        lightColorScheme(
            primary = brand,
            onPrimary = if (brand.luminance() > 0.5f) primary.tone(0.1f) else Color.White,
            primaryContainer = primary.tone(0.9f),
            onPrimaryContainer = primary.tone(0.18f),
            inversePrimary = primary.tone(0.8f),
            secondary = secondary.tone(0.4f),
            onSecondary = Color.White,
            secondaryContainer = secondary.tone(0.9f),
            onSecondaryContainer = secondary.tone(0.15f),
            tertiary = tertiary.tone(0.4f),
            onTertiary = Color.White,
            tertiaryContainer = tertiary.tone(0.9f),
            onTertiaryContainer = tertiary.tone(0.15f),
            background = neutral.tone(0.985f),
            onBackground = neutral.tone(0.1f),
            surface = neutral.tone(0.985f),
            onSurface = neutral.tone(0.1f),
            surfaceVariant = neutralVariant.tone(0.9f),
            onSurfaceVariant = neutralVariant.tone(0.32f),
            surfaceTint = brand,
            inverseSurface = neutral.tone(0.2f),
            inverseOnSurface = neutral.tone(0.95f),
            error = error.tone(0.42f),
            onError = Color.White,
            errorContainer = error.tone(0.92f),
            onErrorContainer = error.tone(0.2f),
            outline = neutralVariant.tone(0.5f),
            outlineVariant = neutralVariant.tone(0.82f),
            surfaceBright = neutral.tone(0.985f),
            surfaceDim = neutral.tone(0.87f),
            surfaceContainerLowest = Color.White,
            surfaceContainerLow = neutral.tone(0.965f),
            surfaceContainer = neutral.tone(0.945f),
            surfaceContainerHigh = neutral.tone(0.925f),
            surfaceContainerHighest = neutral.tone(0.9f),
        )
    } else {
        darkColorScheme(
            primary = primary.tone(0.8f),
            onPrimary = primary.tone(0.2f),
            primaryContainer = primary.tone(0.3f),
            onPrimaryContainer = primary.tone(0.9f),
            inversePrimary = brand,
            secondary = secondary.tone(0.8f),
            onSecondary = secondary.tone(0.2f),
            secondaryContainer = secondary.tone(0.28f),
            onSecondaryContainer = secondary.tone(0.9f),
            tertiary = tertiary.tone(0.8f),
            onTertiary = tertiary.tone(0.2f),
            tertiaryContainer = tertiary.tone(0.3f),
            onTertiaryContainer = tertiary.tone(0.9f),
            background = neutral.tone(0.07f),
            onBackground = neutral.tone(0.9f),
            surface = neutral.tone(0.07f),
            onSurface = neutral.tone(0.9f),
            surfaceVariant = neutralVariant.tone(0.3f),
            onSurfaceVariant = neutralVariant.tone(0.8f),
            surfaceTint = primary.tone(0.8f),
            inverseSurface = neutral.tone(0.9f),
            inverseOnSurface = neutral.tone(0.2f),
            error = error.tone(0.8f),
            onError = error.tone(0.2f),
            errorContainer = error.tone(0.3f),
            onErrorContainer = error.tone(0.9f),
            outline = neutralVariant.tone(0.6f),
            outlineVariant = neutralVariant.tone(0.3f),
            surfaceBright = neutral.tone(0.24f),
            surfaceDim = neutral.tone(0.07f),
            surfaceContainerLowest = neutral.tone(0.04f),
            surfaceContainerLow = neutral.tone(0.1f),
            surfaceContainer = neutral.tone(0.12f),
            surfaceContainerHigh = neutral.tone(0.16f),
            surfaceContainerHighest = neutral.tone(0.2f),
        )
    }
}

/** Extra colours Material 3 doesn't have a slot for (e.g. "correct answer" green). */
@Immutable
data class ExtraColors(val correct: Color)

val LocalExtraColors = staticCompositionLocalOf { ExtraColors(correct = CorrectGreen) }

/**
 * The app theme. Wrap any screen (or preview) in DevPathTheme { ... } and every
 * MaterialTheme.colorScheme / typography / shapes call inside picks these values up.
 *
 * Dynamic colour (Android 12+ wallpaper colours) is deliberately NOT used,
 * so BrandPrimary always wins.
 */
@Composable
fun DevPathTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val extraColors = ExtraColors(correct = if (darkTheme) CorrectGreenDark else CorrectGreen)
    CompositionLocalProvider(LocalExtraColors provides extraColors) {
        MaterialTheme(
            colorScheme = brandColorScheme(BrandPrimary, darkTheme),
            typography = Typography,
            shapes = Shapes,
            content = content,
        )
    }
}
