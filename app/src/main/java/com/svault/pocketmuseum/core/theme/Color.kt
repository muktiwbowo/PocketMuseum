package com.svault.pocketmuseum.core.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

// Background & Surface
val museumCream = Color(0xFFF8F6F1)      // Main background (cream)
val white = Color(0xFFFFFFFF)            // Card backgrounds

// Text
val museumDark = Color(0xFF2A2520)       // Primary text (dark brown)
val museumGray = Color(0xFF6B6660)       // Secondary text (medium brown-gray)

// Primary Accent
val museumGold = Color(0xFFB8956A)       // Gold accent (borders, buttons, highlights)

// Category Colors
val accentBurgundy = Color(0xFF8B4545)   // Art category (burgundy/wine)
val accentTeal = Color(0xFF4A7C7E)       // Tech category (teal/cyan)
val accentOlive = Color(0xFF7A8450)      // Nature category (olive green)

val softShadow = Color(0x142A2520)       // Soft shadow with 8% opacity

// Background gradient
val backgroundGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFFF8F6F1),  // museum cream
        Color(0xFFEBE7DD)   // slightly darker beige
    )
)

// Header gradient
val headerGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFFFFFFFF),  // white
        Color(0xFFF8F6F1)   // museum cream
    )
)

// Item image gradients (examples)
val itemGradient1 = Brush.linearGradient(
    colors = listOf(
        Color(0xFFD4C5B0),  // light tan
        Color(0xFFA89375)   // darker tan
    )
)

val itemGradient2 = Brush.linearGradient(
    colors = listOf(
        Color(0xFF6B8E7E),  // sage green
        Color(0xFF4A6B5C)   // darker sage
    )
)