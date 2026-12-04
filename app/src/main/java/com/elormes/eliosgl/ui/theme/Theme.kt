package com.elormes.eliosgl.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val EliOSDarkColorScheme = darkColorScheme(
    primary = NeonBlue,
    onPrimary = Color(0xFF04101E),
    primaryContainer = Color(0xFF122C52),
    onPrimaryContainer = TextPrimary,
    secondary = ElectricCyan,
    onSecondary = Color(0xFF03151A),
    secondaryContainer = Color(0xFF103344),
    onSecondaryContainer = TextPrimary,
    tertiary = CyberPurple,
    onTertiary = Color(0xFF170529),
    background = VoidNavy,
    onBackground = TextPrimary,
    surface = DeepConsoleSurface,
    onSurface = TextPrimary,
    surfaceVariant = CardSlate,
    onSurfaceVariant = TextSecondary,
    outline = BorderGlow
)

val EliOSTypography = Typography(
    headlineLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Black,
        fontStyle = FontStyle.Italic,
        fontSize = 30.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.5).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 16.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp
    )
)

@Composable
fun EliOSTheme(
    accentMode: String = "neon_blue",
    content: @Composable () -> Unit
) {
    val activePrimary = when (accentMode) {
        "cyber_purple" -> CyberPurple
        "electric_cyan" -> ElectricCyan
        else -> NeonBlue
    }
    val scheme = EliOSDarkColorScheme.copy(
        primary = activePrimary,
        secondary = if (accentMode == "electric_cyan") NeonBlue else ElectricCyan
    )

    MaterialTheme(
        colorScheme = scheme,
        typography = EliOSTypography,
        content = content
    )
}
