package com.tikkie.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val TikkieDarkColorScheme = darkColorScheme(
    primary = AccentTeal,
    secondary = PrimaryPurple,
    tertiary = AmountGold,
    background = DarkBackground,
    surface = CardBackground,
    onPrimary = TextWhite,
    onSecondary = TextWhite,
    onTertiary = DarkBackground,
    onBackground = TextWhite,
    onSurface = TextWhite,
)

@Composable
fun TikkieTheme(
    darkTheme: Boolean = true, // Always use dark theme for Tikkie
    content: @Composable () -> Unit
) {
    val colorScheme = TikkieDarkColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkBackground.toArgb()
            window.navigationBarColor = BottomNavBackground.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

