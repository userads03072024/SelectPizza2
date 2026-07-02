package com.selectpizza.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val scheme = lightColorScheme(
    background = Background,
    surface = Card,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
)

@Composable
fun SelectPizzaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = scheme,
        content = content,
    )
}
