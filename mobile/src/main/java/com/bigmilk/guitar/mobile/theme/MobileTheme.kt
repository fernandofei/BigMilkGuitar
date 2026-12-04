package com.bigmilk.guitar.mobile.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object MobileColors {
    val Background = Color(0xFF0A0A0E)
    val SurfaceDark = Color(0xFF15151C)
    val SurfaceElevated = Color(0xFF21212B)
    val CandyAppleRed = Color(0xFFD91E3A)
    val CandyAppleRedDark = Color(0xFF8C1023)
    val CrimsonGlow = Color(0xFFFF4D67)
    val MapleWarm = Color(0xFFE7C796)
    val TuneGreen = Color(0xFF2EE57D)
    val TuneAmber = Color(0xFFFFB72B)
    val TuneRed = Color(0xFFFF4D5E)
    val TextPrimary = Color(0xFFF6F6F8)
    val TextSecondary = Color(0xFFA2A2B0)
    val BorderSubtle = Color(0xFF2A2A35)
}

private val BigMilkDarkColorScheme = darkColorScheme(
    primary = MobileColors.CandyAppleRed,
    onPrimary = Color.White,
    primaryContainer = MobileColors.CandyAppleRedDark,
    onPrimaryContainer = Color.White,
    secondary = MobileColors.MapleWarm,
    onSecondary = Color.Black,
    background = MobileColors.Background,
    onBackground = MobileColors.TextPrimary,
    surface = MobileColors.SurfaceDark,
    onSurface = MobileColors.TextPrimary,
    surfaceVariant = MobileColors.SurfaceElevated,
    onSurfaceVariant = MobileColors.TextSecondary,
    outline = MobileColors.BorderSubtle,
    error = MobileColors.TuneRed
)

@Composable
fun BigMilkMobileTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = BigMilkDarkColorScheme,
        content = content
    )
}
