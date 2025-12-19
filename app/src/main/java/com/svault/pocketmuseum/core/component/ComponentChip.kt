package com.svault.pocketmuseum.core.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.svault.pocketmuseum.core.theme.museumGold
import com.svault.pocketmuseum.core.theme.museumGray
import com.svault.pocketmuseum.core.theme.white

@Composable
fun ComponentChip(
    category: String,
    isSelected: Boolean = false,
    onClick: () -> Unit = {}
) {
    val backgroundColor = if (isSelected) museumGold else white
    val textColor = if (isSelected) white else museumGray

    Text(
        text = category,
        modifier = Modifier
            .clickable(onClick = onClick)
            .background(backgroundColor, CircleShape)
            .border(1.dp, color = museumGold, CircleShape)
            .padding(vertical = 8.dp, horizontal = 16.dp),
        color = textColor,
        style = MaterialTheme.typography.bodyMedium
    )
}