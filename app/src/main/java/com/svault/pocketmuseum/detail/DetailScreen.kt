package com.svault.pocketmuseum.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.Create
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Face
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.svault.pocketmuseum.core.theme.PocketMuseumTheme
import com.svault.pocketmuseum.core.theme.museumCream
import com.svault.pocketmuseum.core.theme.museumGold
import com.svault.pocketmuseum.core.theme.museumGray
import com.svault.pocketmuseum.core.theme.white
import com.svault.pocketmuseum.presentation.viewmodel.CollectionViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun DetailScreen(
    navController: NavHostController,
    itemId: Int = 0,
    itemName: String = "",
    itemCategory: String = "",
    viewModel: CollectionViewModel = koinViewModel()
) {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { paddingValues ->
        Column(
            modifier = Modifier.padding(paddingValues)
        ) {
            DetailTopBar(
                onBackClick = { navController.popBackStack() },
                onDeleteClick = {
                    viewModel.deleteCollection(itemId)
                    navController.popBackStack()
                }
            )

            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = 2.dp,
                color = museumGold
            )

            DetailContent(
                itemName = itemName,
                itemCategory = itemCategory
            )
        }
    }
}

@Composable
fun DetailContent(
    itemName: String = "Vintage Brass Compass",
    itemCategory: String = "Vintage"
) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .size(300.dp)
                .border(2.dp, museumGold, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center

        ) {
            Icon(
                imageVector = Icons.Outlined.Face,
                contentDescription = "Image Placeholder",
                tint = museumGold,
                modifier = Modifier.size(48.dp)
            )
        }

        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .size(24.dp)
        )

        Text(
            modifier = Modifier.fillMaxWidth(),
            text = itemName,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )

        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .size(8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(museumCream)
                .height(IntrinsicSize.Min)
        ) {

            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(color = museumGold)
            )

            Text(
                text = "A brass compass from the 1940s with original leather case. Found at an antique market in Brooklyn. The patina shows authentic aging and the mechanism still works perfectly.",
                modifier = Modifier.padding(16.dp),
                fontSize = 18.sp,
                color = museumGray
            )
        }

        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .size(24.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, museumGold, RoundedCornerShape(12.dp))
                    .padding(14.dp)
            ) {
                Text(
                    text = "CATEGORY",
                    fontSize = 11.sp,
                    color = museumGray,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = itemCategory,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, museumGold, RoundedCornerShape(12.dp))
                    .padding(14.dp)
            ) {
                Text(
                    text = "DATE ACQUIRED",
                    fontSize = 11.sp,
                    color = museumGray,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Dec 19, 2025",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun DetailTopBar(
    onBackClick: () -> Unit = {},
    onDeleteClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(museumCream)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(modifier = Modifier.size(56.dp), onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back Button",
                tint = museumGold,
                modifier = Modifier
                    .border(2.dp, museumGold, RoundedCornerShape(8.dp))
                    .background(white, RoundedCornerShape(8.dp))
                    .padding(8.dp)
            )
        }

        Row {
            IconButton(modifier = Modifier.size(56.dp), onClick = {
                // navigate back to home screen
            }) {
                Icon(
                    imageVector = Icons.Outlined.Create,
                    contentDescription = "Back Button",
                    tint = museumGold,
                    modifier = Modifier
                        .border(2.dp, museumGold, RoundedCornerShape(8.dp))
                        .background(white, RoundedCornerShape(8.dp))
                        .padding(8.dp)
                )
            }

            IconButton(modifier = Modifier.size(56.dp), onClick = onDeleteClick) {
                Icon(
                    imageVector = Icons.Outlined.Delete,
                    contentDescription = "Delete Button",
                    tint = museumGold,
                    modifier = Modifier
                        .border(2.dp, museumGold, RoundedCornerShape(8.dp))
                        .background(white, RoundedCornerShape(8.dp))
                        .padding(8.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {
    PocketMuseumTheme {
        DetailScreen(
            navController = rememberNavController(),
            itemName = "Vintage Brass Compass",
            itemCategory = "Vintage"
        )
    }
}