package com.example.lab2_g10_mad.ui.screens.homepage

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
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
private val ColorTagGreen = Color(0xFF8BC34A).copy(alpha = 0.8f)

@Composable
fun HomeScreen(
    recommendedForYouRecipes: List<RecipeCard>,
    mostSavedRecipes: List<RecipeCard>,
    yourFollows: List<RecipeCard>,
    onRecommended: () -> Unit = {},
    onMostSaved: () -> Unit = {},
    onRecipeClick: (String) -> Unit = {},
    onNotification: () -> Unit = {}
) {

    Scaffold(
        topBar = { HomeHeader(onNotification) },
        containerColor = BackgroundPink
    ) {
        innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(BackgroundPink),
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp)
        ) {
            item {
                HomeSection(title = "Recommended for you", onRecommended) {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.padding(bottom = 24.dp)
                    ) {
                        items(recommendedForYouRecipes) { recipe ->
                            RecipeCardComponent(
                                recipe = recipe,
                                onClick = { onRecipeClick(it) },
                                modifier = Modifier.width(250.dp)
                            )
                        }
                    }
                }
            }

            item {
                HomeSection(title = "Most saved", onMostSaved) {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.padding(bottom = 24.dp)
                    ) {
                        items(mostSavedRecipes) { recipe ->
                            RecipeCardComponent(
                                recipe = recipe,
                                onClick = { onRecipeClick(it) },
                                modifier = Modifier.width(250.dp)
                            )
                        }
                    }
                }
            }

            item {
                HomeSection(title = "Your follows", showViewAll = false, onClick = {}) {
                }
            }

            items(yourFollows) { follow ->
                Box(modifier = Modifier
                    //.padding(horizontal = 24.dp)
                    .padding(bottom = 16.dp)
                    .padding(top = 16.dp)
                    /*.padding(horizontal = 100.dp)
                    .padding(bottom = 16.dp)
                    .padding(top = 16.dp)*/
                ) {
                    FollowsCard(follow) { onRecipeClick(follow.id) }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeHeader(onNotification: () -> Unit) {
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = ColorBackground
        ),
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_cutlery),
                    contentDescription = null,
                    tint = ColorOrange,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "Love 4 cooking",
                    color = ColorBrown,
                    fontFamily = JakartaPlusSans,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
        },
        actions = {
            IconButton(onClick = onNotification) {
                Icon(
                    imageVector = Icons.Outlined.Notifications,
                    contentDescription = "Notifications",
                    tint = ColorBrown
                )
            }
        }
    )
}

@Composable
private fun HomeSection(
    title: String,
    onClick: () -> Unit,
    showViewAll: Boolean = true,
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                color = ColorBrown,
                fontFamily = JakartaPlusSans,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
            if (showViewAll) {
                ViewAllButton(onClick)
            }
        }
        content()
    }
}


@Composable
fun ViewAllButton(
    onClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier
            .clickable {
                println("DEBUG: Il pulsante View All è stato cliccato!")
                onClick()
            }
    ) {
        Text(
            text = "View all",
            color = ColorOrange,
            fontFamily = JakartaPlusSans,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp
        )
        Icon(
            painter = painterResource(id = R.drawable.arrow_icon),
            contentDescription = null,
            tint = ColorOrange,
            modifier = Modifier
                .size(10.dp)
                .graphicsLayer(rotationZ = 180f)
        )
    }
}

@Composable
private fun CarouselRecipeCard(recipe: RecipeCard, onRecipeClick: (String) -> Unit) {
    Column(
        modifier = Modifier
            //.width(200.dp)
            .background(Color.White, shape = RoundedCornerShape(16.dp))
            .clickable { onRecipeClick(recipe.id) },
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .clip(RoundedCornerShape(16.dp))
        ) {
            AsyncImage(
                model = recipe.imageURL,
                contentDescription = recipe.recipeName,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                placeholder = painterResource(id = R.drawable.recipie_card_placeholder),
                error = painterResource(id = R.drawable.recipie_card_placeholder)
            )
        }
        
        Text(
            text = recipe.recipeName,
            color = ColorBrown,
            fontFamily = JakartaPlusSans,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(horizontal = 4.dp)
            ) {
            Icon(
                painter = painterResource(id = R.drawable.clock_icon),
                contentDescription = null,
                tint = ColorBrown.copy(alpha = 0.6f),
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = "${recipe.prepTime} mins \u2022 ${recipe.rating}",
                color = ColorBrown.copy(alpha = 0.6f),
                fontFamily = JakartaPlusSans,
                fontSize = 13.sp
            )
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = ColorBrown.copy(alpha = 0.6f),
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
private fun FollowsCard(recipe: RecipeCard, onRecipeClick: (String) -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(9f / 10f)
                .aspectRatio(1.6f)
                .clip(RoundedCornerShape(24.dp))
                .clickable { onRecipeClick(recipe.id) }
        ) {
            AsyncImage(
                model = recipe.imageURL,
                contentDescription = recipe.recipeName,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                placeholder = painterResource(id = R.drawable.recipie_card_placeholder),
                error = painterResource(id = R.drawable.recipie_card_placeholder)
            )


            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f)),
                            startY = 100f
                        )
                    )
            )

            // Tag
            Surface(
                modifier = Modifier.padding(12.dp),
                shape = RoundedCornerShape(8.dp),
                color = ColorTagGreen
            ) {
                Text(
                    text = "${recipe.prepTime} MIN",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontFamily = JakartaPlusSans
                )
            }

            // Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(1f / 5f),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text(
                        text = recipe.recipeName,
                        color = Color.White,
                        fontFamily = JakartaPlusSans,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        maxLines = 1
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.profile_image_placeholder),
                        contentDescription = null,
                        modifier = Modifier
                            .size(20.dp)
                            .clip(CircleShape)
                    )
                    Text(
                        text = recipe.subTitle,
                        color = Color.White,
                        fontFamily = JakartaPlusSans,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = false)
@Composable
private fun HomeScreenPreview() {

}
