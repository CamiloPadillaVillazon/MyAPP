package com.example.myapplication.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme

// Paleta base
val Cyan = Color(0xFF06B6D4)
val CyanSoft = Color(0xFF67E8F9)
val BgTop = Color(0xFFEFFAFB)
val BgBottom = Color(0xFFF7FBFF)
val ErrorSoft = Color(0xFFFCA5A5)

val LightColors = lightColorScheme(
    primary = Cyan,
    onPrimary = Color.White,
    secondary = CyanSoft,
    onSecondary = Color.Black,
    background = BgBottom,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black,
    surfaceVariant = BgTop,
    error = ErrorSoft,
    onError = Color.Black
)

val DarkColors = darkColorScheme(
    primary = Cyan,
    onPrimary = Color.Black,
    secondary = CyanSoft,
    onSecondary = Color.Black,
    background = Color(0xFF0F172A),
    onBackground = Color(0xFFE2E8F0),
    surface = Color(0xFF111827),
    onSurface = Color(0xFFE5E7EB),
    surfaceVariant = Color(0xFF0B1220),
    error = Color(0xFF7F1D1D),
    onError = Color.White
)

// Tokens utilitarios
object ThemeTokens {
    val GradientTop = BgTop
    val GradientBottom = BgBottom
    const val CardRadius = 20
    const val GridRadius = 16
}
