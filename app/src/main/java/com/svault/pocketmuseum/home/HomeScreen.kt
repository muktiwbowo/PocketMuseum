package com.svault.pocketmuseum.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.svault.pocketmuseum.core.navigation.Screen
import com.svault.pocketmuseum.core.component.ComponentCard
import com.svault.pocketmuseum.core.component.ComponentChip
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
import com.svault.pocketmuseum.data.DataCollection

@Composable
fun HomeScreen(navController: NavHostController) {
    val categories = listOf("All", "Art", "Book", "Tech", "Nature", "Vintage")
    val collections = getDummyCollections()

    var selectedCategory by remember { mutableStateOf("All") }

    val filteredCollections = if (selectedCategory == "All") {
        collections
    } else {
        collections.filter { it.category == selectedCategory }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screen.Add.route) },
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
                            text = "${filteredCollections.size} ARTIFACTS",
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
                            ComponentChip(
                                category = category,
                                isSelected = category == selectedCategory,
                                onClick = { selectedCategory = category }
                            )
                        }
                    }

                    HorizontalDivider(
                        color = museumGold,
                        thickness = 1.dp
                    )
                }
            }

            items(filteredCollections.chunked(2)) { rowItems ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { item ->
                        ComponentCard(
                            item = item,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                navController.navigate(
                                    Screen.Detail.createRoute(
                                        itemId = item.id,
                                        itemName = item.name,
                                        itemCategory = item.category
                                    )
                                )
                            }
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

private fun getDummyCollections(): List<DataCollection> {
    return listOf(
        DataCollection(
            id = 1,
            name = "Ancient Vase",
            category = "Art",
            gradient = itemGradient1
        ),
        DataCollection(
            id = 2,
            name = "Vintage Camera",
            category = "Tech",
            gradient = itemGradient2
        ),
        DataCollection(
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
        DataCollection(
            id = 4,
            name = "Rare Manuscript",
            category = "Book",
            gradient = itemGradient1
        ),
        DataCollection(
            id = 5,
            name = "Antique Telescope",
            category = "Tech",
            gradient = Brush.linearGradient(
                colors = listOf(accentTeal.copy(alpha = 0.3f), accentTeal.copy(alpha = 0.6f))
            )
        ),
        DataCollection(
            id = 6,
            name = "Fossil Collection",
            category = "Nature",
            gradient = Brush.linearGradient(
                colors = listOf(accentOlive.copy(alpha = 0.3f), accentOlive.copy(alpha = 0.6f))
            )
        ),
        DataCollection(
            id = 7,
            name = "Classical Sculpture",
            category = "Art",
            gradient = itemGradient2
        ),
        DataCollection(
            id = 8,
            name = "First Edition Novel",
            category = "Book",
            gradient = Brush.linearGradient(
                colors = listOf(Color(0xFFB39169), Color(0xFF8B6F47))
            )
        ),
        DataCollection(
            id = 9,
            name = "Victorian Jewelry",
            category = "Vintage",
            gradient = Brush.linearGradient(
                colors = listOf(Color(0xFFD4AF37), Color(0xFFAA8B2E))
            )
        ),
        DataCollection(
            id = 10,
            name = "Rare Minerals",
            category = "Nature",
            gradient = itemGradient1
        ),
        DataCollection(
            id = 11,
            name = "Typewriter",
            category = "Vintage",
            gradient = itemGradient2
        ),
        DataCollection(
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
fun HomePreview() {
    PocketMuseumTheme {
        HomeScreen(navController = rememberNavController())
    }
}