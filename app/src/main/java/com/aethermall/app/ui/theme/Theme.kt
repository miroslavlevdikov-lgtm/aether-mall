package com.aethermall.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GRDSHColorScheme = lightColorScheme(
    primary = NavyDark,
    onPrimary = OnPrimaryLight,
    primaryContainer = NavyDark,
    onPrimaryContainer = OnPrimaryLight,
    secondary = GoldAccent,
    onSecondary = NavyDark,
    secondaryContainer = ChipBackground,
    onSecondaryContainer = NavyDark,
    background = BackgroundLight,
    onBackground = OnSurfaceDark,
    surface = SurfaceWhite,
    onSurface = OnSurfaceDark,
    surfaceVariant = BackgroundLight,
    onSurfaceVariant = MutedSlate,
    outline = BorderGray,
    error = Color(0xFFdc3545),
    onError = SurfaceWhite,
)

@Composable
fun ATHLAppGRDSHTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GRDSHColorScheme,
        typography = Typography,
        content = content
    )
}
