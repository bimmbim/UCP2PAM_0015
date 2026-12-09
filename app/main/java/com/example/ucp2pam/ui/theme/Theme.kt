package com.example.ucp2pam.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val TernakKUColorScheme = darkColorScheme(
    primary = ColorTheme.Primary,
    onPrimary = ColorTheme.OnPrimary,
    secondary = ColorTheme.TextSecondary,
    tertiary = ColorTheme.TextTertiary,
    background = ColorTheme.Background,
    onBackground = ColorTheme.TextPrimary,
    surface = ColorTheme.Surface,
    onSurface = ColorTheme.TextPrimary,
    surfaceVariant = ColorTheme.SurfaceVariant,
    onSurfaceVariant = ColorTheme.TextSecondary,
    outline = ColorTheme.Outline,
    outlineVariant = ColorTheme.OutlineLight,
    error = ColorTheme.Error,
    onError = ColorTheme.OnError,
    errorContainer = ColorTheme.ErrorBackground,
    onErrorContainer = ColorTheme.TextPrimary,
    scrim = ColorTheme.BlackSoft,
    surfaceTint = ColorTheme.Primary
)

@Composable
fun UCP2PAMTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.setDecorFitsSystemWindows(window, false)
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = TernakKUColorScheme,
        typography = Typography,
        content = content
    )
}