package com.aethermall.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AetherMallColorScheme = lightColorScheme(
    primary = DeepIndigo,
    onPrimary = Color.White,
    primaryContainer = IndigoMedium,
    onPrimaryContainer = Color.White,
    secondary = TealDark,
    onSecondary = Color.White,
    secondaryContainer = TealLight,
    onSecondaryContainer = TealDeep,
    background = BackgroundLavender,
    onBackground = OnSurfaceDark,
    surface = SurfaceWhite,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantIndigo,
    onSurfaceVariant = OnSurfaceVariantGray,
    outline = OutlineIndigo,
    error = ErrorRed,
    onError = Color.White,
)

@Composable
fun ATHLAppGRDSHTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AetherMallColorScheme,
        typography = Typography,
        content = content
    )
}
