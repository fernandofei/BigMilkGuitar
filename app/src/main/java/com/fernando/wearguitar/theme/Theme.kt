package com.fernando.wearguitar.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Colors
import androidx.wear.compose.material.MaterialTheme

object WearGuitarColors {
    val OledBlack = Color(0xFF000000)
    val SurfaceDark = Color(0xFF16161B)
    val SurfaceElevated = Color(0xFF23232B)
    val CandyAppleRed = Color(0xFFD91E3A)
    val CandyAppleRedDark = Color(0xFF8C1023)
    val CrimsonHighlight = Color(0xFFFF4D67)
    val MapleWarm = Color(0xFFE7C796)
    val TuneGreen = Color(0xFF2EE57D)
    val TuneAmber = Color(0xFFFFB72B)
    val TuneRed = Color(0xFFFF4D5E)
    val TextPrimary = Color(0xFFF6F6F8)
    val TextSecondary = Color(0xFFA8A8B3)
    val DividerSubtle = Color(0xFF2E2E38)
}

private val WearGuitarPalette = Colors(
    primary = WearGuitarColors.CandyAppleRed,
    primaryVariant = WearGuitarColors.CandyAppleRedDark,
    secondary = WearGuitarColors.MapleWarm,
    secondaryVariant = WearGuitarColors.TuneAmber,
    background = WearGuitarColors.OledBlack,
    surface = WearGuitarColors.SurfaceDark,
    error = WearGuitarColors.TuneRed,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = WearGuitarColors.TextPrimary,
    onSurface = WearGuitarColors.TextPrimary,
    onSurfaceVariant = WearGuitarColors.TextSecondary,
    onError = Color.White
)

@Composable
fun WearGuitarTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colors = WearGuitarPalette,
        content = content
    )
}
