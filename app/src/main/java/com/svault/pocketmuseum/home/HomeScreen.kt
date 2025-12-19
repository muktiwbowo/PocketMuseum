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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.svault.pocketmuseum.core.navigation.Screen
import com.svault.pocketmuseum.core.component.ComponentCard
import com.svault.pocketmuseum.core.component.ComponentChip
import com.svault.pocketmuseum.core.theme.PocketMuseumTheme
import com.svault.pocketmuseum.core.theme.museumCream
import com.svault.pocketmuseum.core.theme.museumDark
import com.svault.pocketmuseum.core.theme.museumGold
import com.svault.pocketmuseum.core.theme.museumGray
import com.svault.pocketmuseum.core.theme.white
import com.svault.pocketmuseum.presentation.viewmodel.CollectionViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: CollectionViewModel = koinViewModel()
) {
    val categories = listOf("All", "Art", "Book", "Tech", "Nature", "Vintage")
    val collections by viewModel.collections.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()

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
                                onClick = { viewModel.setSelectedCategory(category) }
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

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    PocketMuseumTheme {
        HomeScreen(navController = rememberNavController())
    }
}