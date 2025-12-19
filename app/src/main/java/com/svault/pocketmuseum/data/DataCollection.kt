package com.svault.pocketmuseum.data

import androidx.compose.ui.graphics.Brush

data class DataCollection(
    val id: Int,
    val name: String,
    val category: String,
    val gradient: Brush,
    val imageUrl: String? = ""
)