package com.example.tankeditor.tankui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun Theme(content: @Composable () -> Unit) {

    val colors = darkColorScheme(
        primary = Color(0xFFFFFFFF),
        onPrimary = Color(0xFF101010),

        secondary = Color(0xFFA6A6A6),

        background = Color(0xFF101010),

        surface = Color(0xFF1C1C1C),
        onSurface = Color(0xFFF2F2F2),

        surfaceVariant = Color(0xFF292929),
        onSurfaceVariant = Color(0xFFA6A6A6),

        outline = Color(0xFF454545)
    )

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}