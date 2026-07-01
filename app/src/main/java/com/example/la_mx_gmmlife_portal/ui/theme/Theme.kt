package com.example.la_mx_gmmlife_portal.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = ZurichBlue,
    secondary = ZurichLightBlue,
    tertiary = ZurichGray,
    background = ZurichBlack,
    surface = ZurichBlack,
    onPrimary = ZurichWhite,
    onSecondary = ZurichWhite,
    onTertiary = ZurichWhite,
    onBackground = ZurichWhite,
    onSurface = ZurichWhite
)

private val LightColorScheme = lightColorScheme(
    primary = ZurichBlue,
    secondary = ZurichLightBlue,
    tertiary = ZurichGray,
    background = ZurichWhite,
    surface = ZurichWhite,
    onPrimary = ZurichWhite,
    onSecondary = ZurichWhite,
    onTertiary = ZurichWhite,
    onBackground = ZurichBlack,
    onSurface = ZurichBlack
)


@Composable
fun LAMXGMMLifePortalTheme(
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