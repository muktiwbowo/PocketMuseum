package com.svault.pocketmuseum.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.svault.pocketmuseum.core.theme.PocketMuseumTheme
import com.svault.pocketmuseum.core.theme.accentBurgundy
import com.svault.pocketmuseum.core.theme.accentOlive
import com.svault.pocketmuseum.core.theme.accentTeal
import com.svault.pocketmuseum.core.theme.itemGradient1
import com.svault.pocketmuseum.core.theme.itemGradient2
import com.svault.pocketmuseum.core.theme.museumCream
import com.svault.pocketmuseum.core.theme.museumDark
import com.svault.pocketmuseum.core.theme.museumGold
import com.svault.pocketmuseum.core.theme.museumGray
import com.svault.pocketmuseum.core.theme.white
import com.svault.pocketmuseum.data.CollectionData

@Composable
fun HomeScreen() {
    val categories = listOf("All", "Art", "Book", "Tech", "Nature", "Vintage")
    val collections = getDummyCollections()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                containerColor = museumGold,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add phrase",
                    tint = white
                )
            }
        }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            stickyHeader {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(museumCream)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                    ) {
                        Text(
                            text = "My Collection",
                            style = MaterialTheme.typography.headlineLarge,
                            color = museumDark,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${collections.size} ARTIFACTS",
                            style = MaterialTheme.typography.bodyMedium,
                            color = museumGray,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                    HorizontalDivider(
                        color = museumGold,
                        thickness = 2.dp
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp)
                    ) {
                        items(items = categories) { category ->
                            CategoryChip(category = category)
                        }
                    }

                    HorizontalDivider(
                        color = museumGold,
                        thickness = 1.dp
                    )
                }
            }

            items(collections.chunked(2)) { rowItems ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { item ->
                        CollectionCard(
                            item = item,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    if (rowItems.size == 1) {
                        Box(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryChip(category: String) {
    Text(
        text = category,
        modifier = Modifier
            .background(white, CircleShape)
            .border(1.dp, color = museumGold, CircleShape)
            .padding(vertical = 8.dp, horizontal = 16.dp),
        color = museumGray,
        style = MaterialTheme.typography.bodyMedium
    )
}

@Composable
private fun CollectionCard(
    item: CollectionData,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = white),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                    .background(item.gradient)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = museumDark,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = item.category,
                    style = MaterialTheme.typography.bodySmall,
                    color = white,
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .background(museumGold, RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

private fun getDummyCollections(): List<CollectionData> {
    return listOf(
        CollectionData(
            id = 1,
            name = "Ancient Vase",
            category = "Art",
            gradient = itemGradient1
        ),
        CollectionData(
            id = 2,
            name = "Vintage Camera",
            category = "Tech",
            gradient = itemGradient2
        ),
        CollectionData(
            id = 3,
            name = "Renaissance Painting",
            category = "Art",
            gradient = Brush.linearGradient(
                colors = listOf(
                    accentBurgundy.copy(alpha = 0.3f),
                    accentBurgundy.copy(alpha = 0.6f)
                )
            )
        ),
        CollectionData(
            id = 4,
            name = "Rare Manuscript",
            category = "Book",
            gradient = itemGradient1
        ),
        CollectionData(
            id = 5,
            name = "Antique Telescope",
            category = "Tech",
            gradient = Brush.linearGradient(
                colors = listOf(accentTeal.copy(alpha = 0.3f), accentTeal.copy(alpha = 0.6f))
            )
        ),
        CollectionData(
            id = 6,
            name = "Fossil Collection",
            category = "Nature",
            gradient = Brush.linearGradient(
                colors = listOf(accentOlive.copy(alpha = 0.3f), accentOlive.copy(alpha = 0.6f))
            )
        ),
        CollectionData(
            id = 7,
            name = "Classical Sculpture",
            category = "Art",
            gradient = itemGradient2
        ),
        CollectionData(
            id = 8,
            name = "First Edition Novel",
            category = "Book",
            gradient = Brush.linearGradient(
                colors = listOf(Color(0xFFB39169), Color(0xFF8B6F47))
            )
        ),
        CollectionData(
            id = 9,
            name = "Victorian Jewelry",
            category = "Vintage",
            gradient = Brush.linearGradient(
                colors = listOf(Color(0xFFD4AF37), Color(0xFFAA8B2E))
            )
        ),
        CollectionData(
            id = 10,
            name = "Rare Minerals",
            category = "Nature",
            gradient = itemGradient1
        ),
        CollectionData(
            id = 11,
            name = "Typewriter",
            category = "Vintage",
            gradient = itemGradient2
        ),
        CollectionData(
            id = 12,
            name = "Ancient Coins",
            category = "Vintage",
            gradient = Brush.linearGradient(
                colors = listOf(Color(0xFFC9B37C), Color(0xFF9A8050))
            )
        )
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PocketMuseumTheme {
        HomeScreen()
    }
}