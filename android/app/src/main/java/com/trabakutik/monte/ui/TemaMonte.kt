package com.trabakutik.monte.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Tema oscuro de alto contraste, pensado para leerse al sol o de noche en
// el monte — no un tema "bonito" sin más.
private val EsquemaOscuro = darkColorScheme(
    primary = Color(0xFF00E5FF),
    secondary = Color(0xFFFF5A3C),
    background = Color(0xFF0B0F14),
    surface = Color(0xFF11161D),
)

@Composable
fun TemaMonte(contenido: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaOscuro,
        content = contenido,
    )
}
