package com.example.ui.theme

import androidx.compose.ui.graphics.Color

enum class AppThemeMode(
    val id: String,
    val title: String,
    val subtitle: String,
    val previewColors: List<Color>
) {
    MONOCHROME(
        id = "mono",
        title = "Monochrome Noir",
        subtitle = "Pure black, charcoal & crisp white",
        previewColors = listOf(Color(0xFF000000), Color(0xFF555555), Color(0xFFFFFFFF))
    ),
    COZY_AMBER(
        id = "amber",
        title = "Cozy Amber",
        subtitle = "Warm retro wooden room & lamp glow",
        previewColors = listOf(Color(0xFF130E24), Color(0xFFFF9E3B), Color(0xFFB3A5E6))
    ),
    CYBERPUNK(
        id = "cyber",
        title = "Cyber Neon",
        subtitle = "Obsidian night with electric cyan & hot pink",
        previewColors = listOf(Color(0xFF0A0E1A), Color(0xFF00F0FF), Color(0xFFFF0055))
    ),
    GAMEBOY(
        id = "gameboy",
        title = "8-Bit Matrix",
        subtitle = "Classic handheld phosphor green",
        previewColors = listOf(Color(0xFF0F380F), Color(0xFF306230), Color(0xFF9BBC0F))
    )
}
