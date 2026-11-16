package com.example.vp_week7.Soal2.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MusicDarkColorScheme = darkColorScheme(
    primary = MusicGreen,
    background = DarkScreenBg,
    surface = SearchFieldBg
)

@Composable
fun MusicTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MusicDarkColorScheme,
        typography = MusicTypography,
        content = content
    )
}
