package com.example.proy_api_star_wars.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

@Composable
fun StarWarsTheme(content: @Composable () -> Unit) {

    val colorScheme = darkColorScheme(
        primary = md_theme_primary,
        background = md_theme_background,
        onBackground = md_theme_onBackground
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography
    ) {
        Surface {
            content()
        }
    }
}