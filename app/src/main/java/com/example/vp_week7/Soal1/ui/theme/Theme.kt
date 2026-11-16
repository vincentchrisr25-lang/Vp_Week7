package com.example.vp_week7.Soal1.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val PokemonDarkScheme = darkColorScheme(
    primary = PokeRed,
    background = DarkBackground,
    surface = CardColor
)

@Composable
fun PokemonTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = PokemonDarkScheme,
        typography = PokemonTypography,
        content = content
    )
}
