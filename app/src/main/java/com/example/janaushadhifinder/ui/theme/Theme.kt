package com.example.janaushadhifinder.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ── All colors as solid values — fixes MIUI invisible text bug ─────────────
val PrimaryBlue        = Color(0xFF1565C0)
val PrimaryBlueDark    = Color(0xFF0D47A1)
val SecondaryGreen     = Color(0xFF2E7D32)
val AccentSaffron      = Color(0xFFE65100)
val AccentGold         = Color(0xFFFFB300)
val SurfaceWhite       = Color(0xFFF8FAFE)
val ErrorRed           = Color(0xFFD32F2F)
val SuccessGreen       = Color(0xFF388E3C)
val NeutralGray        = Color(0xFF616161)
val LightGray          = Color(0xFFF5F5F5)
val BorderGray         = Color(0xFFE0E0E0)
val TextPrimary        = Color(0xFF111111)
val TextSecondary      = Color(0xFF444466)

val LightColorScheme = lightColorScheme(
    primary             = PrimaryBlue,
    onPrimary           = Color.White,
    primaryContainer    = Color(0xFFDEEAFF),
    onPrimaryContainer  = Color(0xFF001846),
    secondary           = SecondaryGreen,
    onSecondary         = Color.White,
    secondaryContainer  = Color(0xFFD4EDDA),
    onSecondaryContainer= Color(0xFF002106),
    background          = SurfaceWhite,
    onBackground        = TextPrimary,
    surface             = Color.White,
    onSurface           = TextPrimary,
    surfaceVariant      = LightGray,
    onSurfaceVariant    = TextSecondary,
    error               = ErrorRed,
    outline             = BorderGray
)

@Composable
fun JanAushadhiFinderTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content     = content
    )
}