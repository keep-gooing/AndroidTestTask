package com.youarelaunched.challenge.ui.screen.vendors.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.Placeable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.youarelaunched.challenge.data.model.Category
import com.youarelaunched.challenge.data.model.Vendor
import com.youarelaunched.challenge.ui.theme.OpenSans

private val GreenActive   = Color(0xFF55C595)
private val GreenInactive = Color(0xFF55C595)
private val GreyPrimary   = Color(0xFF575757)
private val GreySecondary = Color(0xFF949494)

private fun categoryIcon(name: String): ImageVector = when {
    name.contains("cafe", ignoreCase = true) ||
            name.contains("restaurant", ignoreCase = true) -> Icons.Outlined.Restaurant
    name.contains("florist", ignoreCase = true) ||
            name.contains("garden", ignoreCase = true)     -> Icons.Outlined.LocalFlorist
    name.contains("fashion", ignoreCase = true)    -> Icons.Outlined.Checkroom
    name.contains("homeware", ignoreCase = true) ||
            name.contains("home", ignoreCase = true)       -> Icons.Outlined.Home
    name.contains("pet", ignoreCase = true)        -> Icons.Outlined.Pets
    name.contains("health", ignoreCase = true) ||
            name.contains("wellbeing", ignoreCase = true)  -> Icons.Outlined.HealthAndSafety
    name.contains("grocer", ignoreCase = true)     -> Icons.Outlined.ShoppingCart
    name.contains("butcher", ignoreCase = true)    -> Icons.Outlined.SetMeal
    else                                           -> Icons.Outlined.Store
}

@Composable
fun VendorCard(vendor: Vendor, modifier: Modifier = Modifier) {
    var isSaved by remember { mutableStateOf(vendor.isFavorited) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .clip(RoundedCornerShape(16.dp))
        ) {
            AsyncImage(
                model = vendor.coverPhotoUrl,
                contentDescription = vendor.companyName,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0x00323232),
                                Color(0xFF131313)
                            )
                        )
                    )
            )

            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 8.dp, bottom = 8.dp)
                    .background(
                        color = Color.White.copy(alpha = 0.9f),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(
                    text = vendor.areaServed,
                    fontFamily = OpenSans,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = GreyPrimary
                )
            }

            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 10.dp, end = 10.dp)
                    .size(36.dp)
                    .background(
                        color = if (isSaved) GreenActive else Color.White,
                        shape = CircleShape
                    )
                    .clickable { isSaved = !isSaved },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isSaved) Icons.Filled.Bookmark
                    else Icons.Outlined.BookmarkBorder,
                    contentDescription = if (isSaved) "Saved" else "Save",
                    tint = if (isSaved) Color.White else GreenInactive,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Column(
            modifier = Modifier.padding(
                top = 10.dp
            )
        ) {
            Text(
                text = vendor.companyName,
                fontFamily = OpenSans,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                lineHeight = 22.sp,
                letterSpacing = (-0.41).sp,
                color = GreyPrimary
            )

            if (vendor.categories.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                CategoriesFlowRow(categories = vendor.categories.take(4))
            }

            if (vendor.tags.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = vendor.tags.joinToString(separator = " • ", prefix = "• "),
                    fontFamily = OpenSans,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    lineHeight = 18.sp,
                    letterSpacing = (-0.41).sp,
                    color = GreySecondary
                )
            }
        }
    }
}

@Composable
private fun CategoriesFlowRow(categories: List<Category>) {
    Layout(
        content = {
            categories.forEach { category ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = categoryIcon(category.name),
                        contentDescription = category.name,
                        modifier = Modifier.size(22.dp),
                        tint = GreyPrimary
                    )
                    Text(
                        text = category.name,
                        fontFamily = OpenSans,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        letterSpacing = (-0.41).sp,
                        color = GreyPrimary
                    )
                }
            }
        },
        modifier = Modifier.fillMaxWidth()
    ) { measurables, constraints ->
        val hGap = 14.dp.roundToPx()
        val vGap = 8.dp.roundToPx()

        val placeables = measurables.map { it.measure(constraints.copy(minWidth = 0)) }

        val rows = mutableListOf<MutableList<Placeable>>()
        var currentRow = mutableListOf<Placeable>()
        var currentRowWidth = 0

        placeables.forEach { placeable ->
            val itemWidth = if (currentRow.isEmpty()) {
                placeable.width
            } else {
                currentRowWidth + hGap + placeable.width
            }

            if (itemWidth > constraints.maxWidth && currentRow.isNotEmpty()) {
                rows.add(currentRow)
                currentRow = mutableListOf(placeable)
                currentRowWidth = placeable.width
            } else {
                currentRow.add(placeable)
                currentRowWidth = itemWidth
            }
        }
        if (currentRow.isNotEmpty()) rows.add(currentRow)

        val totalHeight = rows.sumOf { row ->
            row.maxOf { it.height }
        } + vGap * (rows.size - 1).coerceAtLeast(0)

        layout(constraints.maxWidth, totalHeight) {
            var y = 0
            rows.forEach { row ->
                var x = 0
                val rowHeight = row.maxOf { it.height }
                row.forEach { placeable ->
                    placeable.placeRelative(x, y)
                    x += placeable.width + hGap
                }
                y += rowHeight + vGap
            }
        }
    }
}
