package com.example.basdai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
internal fun BasdaiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF226C63),
            onPrimary = Color.White,
            secondary = Color(0xFF6B5F2A),
            surface = Color(0xFFF8FAF8),
            surfaceVariant = Color(0xFFE7EFEC),
            onSurface = Color(0xFF17201D)
        ),
        typography = MaterialTheme.typography,
        content = content
    )
}
