package com.example.ucp2pam.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// Warna tema mode terang
private val LightColorScheme = lightColorScheme(
    primary = HijauTua,
    onPrimary = Color.White,
    primaryContainer = HijauMuda,
    onPrimaryContainer = HijauGelap,
    secondary = Coklat,
    onSecondary = Color.White,
    secondaryContainer = CoklatMuda,
    onSecondaryContainer = CoklatGelap,
    tertiary = Jerami,
    onTertiary = CoklatGelap,
    background = LatarTerang,
    onBackground = TeksTerang,
    surface = LatarTerang,
    onSurface = TeksTerang,
    surfaceContainerHighest = KartuTerang,
    error = MerahTerjual,
    errorContainer = MerahMuda,
    onErrorContainer = MerahGelap
)

// Warna tema mode gelap
private val DarkColorScheme = darkColorScheme(
    primary = HijauTerang,
    onPrimary = HijauGelap,
    primaryContainer = HijauMalam,
    onPrimaryContainer = HijauMuda,
    secondary = CoklatTerang,
    onSecondary = CoklatGelap,
    secondaryContainer = CoklatMalam,
    onSecondaryContainer = CoklatMuda,
    tertiary = JeramiTerang,
    onTertiary = CoklatGelap,
    background = LatarGelap,
    onBackground = TeksGelap,
    surface = LatarGelap,
    onSurface = TeksGelap,
    surfaceContainerHighest = KartuGelap,
    error = MerahTerjualTerang,
    errorContainer = MerahMalam,
    onErrorContainer = MerahMuda
)

@Composable
fun UCP2PAMTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dimatikan agar warna TernakKU tidak diganti warna wallpaper (Android 12+)
    dynamicColor: Boolean = false,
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