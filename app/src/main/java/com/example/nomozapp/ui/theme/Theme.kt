package com.example.nomozapp.ui.theme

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


private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF264775).copy(alpha = 0.8f),   // Midnight Blue
    secondary = Color(0xFF327035).copy(alpha = 0.2f), // Islamic Green
    tertiary = Color(0xFFFBC02D),  // Golden Amber
    background = Color(0xFF545454),
    surface = Color(0xFF1C1521),
    surfaceVariant = Color(0xFF3B3F4A), // 🔥 Cardlar uchun yanada ochroq kulrang
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White,
    surfaceDim = Color(0xFF274979),
    surfaceBright = Color(0xFF3E4824),
    surfaceContainerLow = Color.Black,

    primaryContainer = DarkBlueNight.copy(0.9f),
    secondaryContainer = SkyBlueNight.copy(0.85f),
    tertiaryContainer = TealGreenNight.copy(0.85f),
    surfaceContainer = DeepGreenNight.copy(0.9f)


)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF22717C),   // Sky Blue
    secondary = Color(0xFF066532).copy(alpha = 0.7f), // Islamic Green
    tertiary = Color(0xFFFFC107),  // Golden Yellow
    background = Color(0xFFE7E7E7),
    surface = Color(0xFF1F1F1F),
    surfaceVariant = Color(0xFFBDBDBD), // 🔥 Cardlar uchun oq
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.Black,
    onBackground = Color.Black,
    onSurface = Color.Black,
    surfaceDim = Color(0xFF274979),
    surfaceBright = Color(0xFF3E4824),
    surfaceContainerLow = Color(0xFF689BBE),

    primaryContainer = DarkBlue,
    secondaryContainer = SkyBlue,
    tertiaryContainer = TealGreen,
    surfaceContainer = DeepGreen

)



@Composable
fun NomozAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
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
        content = content
    )
}