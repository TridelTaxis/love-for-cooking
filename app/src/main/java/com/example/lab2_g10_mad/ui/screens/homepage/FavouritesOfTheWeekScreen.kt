package com.example.lab2_g10_mad.ui.screens.homepage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.ui.components.explorePage.RecipeCardComponent
import com.example.lab2_g10_mad.ui.model.DifficultyUI
import com.example.lab2_g10_mad.ui.model.RecipeCard
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.Lab2_g10_madTheme

private val ColorBrown = Color(0xFF3E211D)
private val ColorBackground = Color(0xFFFDF0ED)
private val ColorOrange = Color(0xFFAB2D00)
private val ColorLightOrange = Color(0xFFFFE4DE)
private val ColorStar = Color(0xFFFFB800)
private val ColorTagGreen = Color(0xFF8BC34A)


@Composable
fun FavouritesOfTheWeekScreen(
    onBackClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .height(56.dp)
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.arrow_icon),
                        contentDescription = "Back",
                        tint = ColorOrange,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        },
        containerColor = BackgroundPink
    ) {
        innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(BackgroundPink)
        ) {

            // Header Section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Favourites of the Week",
                    color = ColorBrown,
                    fontFamily = JakartaPlusSans,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
            }

            // Recipes List
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier.fillMaxSize()
            ) {

            }
        }

    }


}

@Composable
private fun DetailedRecipeCard(recipe: RecipeCard) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            // Image Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                AsyncImage(
                    model = recipe.imageURL,
                    contentDescription = recipe.recipeName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                    placeholder = painterResource(id = R.drawable.recipie_card_placeholder),
                    error = painterResource(id = R.drawable.recipie_card_placeholder)
                )

                // Save Icon
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.9f)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.save_icon),
                        contentDescription = null,
                        tint = ColorOrange,
                        modifier = Modifier.padding(6.dp).size(18.dp)
                    )
                }

                // Tag (e.g., Italian)
                if (recipe.recipeName.contains("Penne") || recipe.recipeName.contains("Spaghetti")) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(12.dp),
                        shape = RoundedCornerShape(6.dp),
                        color = ColorTagGreen.copy(alpha = 0.9f)
                    ) {
                        Text(
                            text = "Italian",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            // Content
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Rating Row
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = ColorStar,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "${recipe.rating}",
                        color = ColorBrown,
                        fontFamily = JakartaPlusSans,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Text(
                        text = "(128)", // Mock review count
                        color = ColorBrown.copy(alpha = 0.5f),
                        fontFamily = JakartaPlusSans,
                        fontSize = 14.sp
                    )
                }

                // Recipe Name
                Text(
                    text = recipe.recipeName,
                    color = ColorBrown,
                    fontFamily = JakartaPlusSans,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                // Info Row
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(
                            painter = painterResource(id = R.drawable.clock_icon),
                            contentDescription = null,
                            tint = ColorBrown.copy(alpha = 0.6f),
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${recipe.prepTime} min",
                            color = ColorBrown.copy(alpha = 0.6f),
                            fontFamily = JakartaPlusSans,
                            fontSize = 14.sp
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_cutlery),
                            contentDescription = null,
                            tint = ColorBrown.copy(alpha = 0.6f),
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = recipe.difficulty.label,
                            color = ColorBrown.copy(alpha = 0.6f),
                            fontFamily = JakartaPlusSans,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = false)
@Composable
private fun FavouritesOfTheWeekPreview() {
    Lab2_g10_madTheme {
        FavouritesOfTheWeekScreen()
    }
}
