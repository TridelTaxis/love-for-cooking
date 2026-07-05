package com.example.lab2_g10_mad.ui.components.explorePage

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.ui.model.DifficultyUI
import com.example.lab2_g10_mad.ui.model.RecipeCard

private val Primary      = Color(0xFFE05C2A)
private val PrimaryLight = Color(0xFFFFF1EB)
private val Surface      = Color(0xFFFAF9F7)
private val OnSurface    = Color(0xFF1C1C1C)
private val Muted        = Color(0xFF9E9E9E)

@Composable
fun RecipeCardComponent(
    recipe: RecipeCard,
    modifier: Modifier = Modifier,
    onClick: (String) -> Unit = {},
    onSaveToggle: (String) -> Unit = {},
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .clickable { onClick(recipe.id) },
    ) {
        Column {
            // Image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.4f)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(Color(0xFFEEEEEE)),
            ) {
                if (recipe.imageURL.isNotBlank()) {
                    AsyncImage(
                        model = recipe.imageURL,
                        contentDescription = recipe.recipeName,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                    )
                }
                Row(
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    recipe.dietaryNeeds.forEach { need ->
                        if (need.isNotBlank()) {
                            Box(
                                modifier = Modifier
                                    .padding(10.dp)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(Color(0xFF8BC34A).copy(alpha = 0.9f))
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(need, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }



                // Save button
//                IconButton(
//                    onClick = { onSaveToggle(recipe.id) },
//                    modifier = Modifier
//                        .align(Alignment.TopEnd)
//                        .padding(4.dp)
//                        .size(36.dp)
//                        .clip(RoundedCornerShape(50))
//                        .background(Color.White.copy(alpha = 0.85f)),
//                ) {
//                    Icon(
//                        imageVector = if (recipe.isSaved) Icons.Default.CheckCircle else Icons.Default.Close,
//                        contentDescription = if (recipe.isSaved) "Saved" else "Save",
//                        tint = Primary,
//                        modifier = Modifier.size(18.dp),
//                    )
//                }
            }

            // Info
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ){
                    recipe.rating?.takeIf { it >= 0 }?.let { rating ->
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(14.dp))
                            Text("%.1f".format(rating), fontSize = 12.sp, color = OnSurface, fontWeight = FontWeight.SemiBold)
                            Text("(${recipe.reviewCount})", fontSize = 12.sp, color = Muted)
                        }
                    }
                }

                Text(
                    text = recipe.recipeName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = OnSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.horizontalScroll(rememberScrollState())
                )
                if (recipe.subTitle.isNotBlank()) {
                    Text(
                        text = recipe.subTitle,
                        fontSize = 12.sp,
                        color = Muted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.horizontalScroll(rememberScrollState())
                    )
                }
                Spacer(Modifier.height(0.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.horizontalScroll(rememberScrollState())
                ) {
                    Text(
                        text = buildString {
                            if (recipe.prepTime >= 0) append("⏱ ${recipe.prepTime} min")
                            append(" • ${recipe.difficulty.label}")
                            if (recipe.courseType.isNotBlank()) append(" • ${recipe.courseType}")
                        },
                        fontSize = 12.sp,
                        color = Muted
                    )
                }
            }
        }
    }
}

private fun difficultyColor(difficulty: DifficultyUI) = when (difficulty) {
    DifficultyUI.EASY   -> Color(0xFF4CAF50)
    DifficultyUI.MEDIUM -> Color(0xFFFF9800)
    DifficultyUI.HARD   -> Color(0xFFF44336)
}

@Preview(showBackground = true)
@Composable
private fun RecipeCardPreview() {
    RecipeCardComponent(
        recipe = RecipeCard(
            id = "1",
            recipeName = "Spaghetti alla Carbonara",
            subTitle = "Chef Marco · Italian",
            rating = 4.8f,
            difficulty = DifficultyUI.EASY,
            prepTime = 30,
            isSaved = false,
        ),
        modifier = Modifier.width(250.dp)
    )
}
