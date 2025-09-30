

package com.example.monitoreoapp

import androidx.compose.ui.graphics.Color

/**
 * Objeto Singleton para mantener todas las definiciones de colores de la aplicación.
 * Esto asegura que sean accesibles en todo el código sin errores de alcance.
 */
object AppColors {
    // Colores principales del tema oscuro/verde
    val DarkGreenBackground = Color(0xFF1B3D2B)
    val DarkerGreenGradient = Color(0xFF11291A)
    val LighterGreenGradient = Color(0xFF33583F)

    // Colores de texto y acento
    val PrimaryTextColor = Color.White
    val SecondaryTextColor = Color(0xFFCCCCCC)
    val ProfileYellow = Color(0xFFFFC107)

    // Colores de tarjetas y UI transparente
    val CardBackgroundGlass = Color.White.copy(alpha = 0.08f)
    val CardBorderColor = Color.White.copy(alpha = 0.2f)
}