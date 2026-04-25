package com.example.mealapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val WarmOrange = Color(0xFFFF6B35)
private val DeepBrown = Color(0xFF2D1B00)
private val CreamWhite = Color(0xFFFFF8F0)
private val LightOrange = Color(0xFFFFE0CC)
private val MutedBrown = Color(0xFF8B5E3C)

private val MealColorScheme = lightColorScheme(
    primary = WarmOrange,
    onPrimary = Color.White,
    primaryContainer = LightOrange,
    onPrimaryContainer = DeepBrown,
    secondary = MutedBrown,
    onSecondary = Color.White,
    background = CreamWhite,
    onBackground = DeepBrown,
    surface = Color.White,
    onSurface = DeepBrown,
    surfaceVariant = Color(0xFFF5EBE0),
    onSurfaceVariant = MutedBrown,
    error = Color(0xFFB00020),
    onError = Color.White
)

@Composable
fun MealAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MealColorScheme,
        content = content
    )
}
