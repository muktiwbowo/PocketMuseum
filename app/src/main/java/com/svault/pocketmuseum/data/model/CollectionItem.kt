package com.svault.pocketmuseum.data.model

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "collection_items")
data class CollectionItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val description: String = "",
    val category: String,
    val dateAcquired: String = "",
    val gradientType: Int = 0,
    val imagePath: String? = null
) {
    @Ignore
    fun getGradient(): Brush {
        return when (gradientType) {
            1 -> Brush.linearGradient(
                colors = listOf(
                    Color(0xFFD4C5B0),
                    Color(0xFFA89375)
                )
            )
            2 -> Brush.linearGradient(
                colors = listOf(
                    Color(0xFF6B8E7E),
                    Color(0xFF4A6B5C)
                )
            )
            3 -> Brush.linearGradient(
                colors = listOf(
                    Color(0xFF8B4545).copy(alpha = 0.3f),
                    Color(0xFF8B4545).copy(alpha = 0.6f)
                )
            )
            4 -> Brush.linearGradient(
                colors = listOf(
                    Color(0xFF4A7C7E).copy(alpha = 0.3f),
                    Color(0xFF4A7C7E).copy(alpha = 0.6f)
                )
            )
            5 -> Brush.linearGradient(
                colors = listOf(
                    Color(0xFF7A8450).copy(alpha = 0.3f),
                    Color(0xFF7A8450).copy(alpha = 0.6f)
                )
            )
            6 -> Brush.linearGradient(
                colors = listOf(
                    Color(0xFFB39169),
                    Color(0xFF8B6F47)
                )
            )
            7 -> Brush.linearGradient(
                colors = listOf(
                    Color(0xFFD4AF37),
                    Color(0xFFAA8B2E)
                )
            )
            8 -> Brush.linearGradient(
                colors = listOf(
                    Color(0xFFC9B37C),
                    Color(0xFF9A8050)
                )
            )
            else -> Brush.linearGradient(
                colors = listOf(
                    Color(0xFFD4C5B0),
                    Color(0xFFA89375)
                )
            )
        }
    }
}
