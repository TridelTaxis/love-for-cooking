package com.example.lab2_g10_mad.ui.screens.shopping

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.ui.model.IngredientUI
import com.example.lab2_g10_mad.ui.model.RecipeShoppingUI
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.Lab2_g10_madTheme
import com.example.lab2_g10_mad.ui.viewmodel.ShoppingListViewModel

// ─── Colors ───────────────────────────────────────────────────────────────────

private val ColorBrown        = Color(0xFF3E211D)
private val ColorOrangeStart  = Color(0xFFD94F2B)
private val ColorCardBg       = Color(0xFFFEF7F5)
private val ColorItemBg       = Color.White
private val ColorMutedText    = ColorBrown.copy(alpha = 0.5f)
private val Muted     = Color(0xFF9E9E9E)
private val OnSurface = Color(0xFF1C1C1C)

private val GradientOrange = Brush.horizontalGradient(
    colors = listOf(ColorOrangeStart, Color(0xFFFF7851))
)

// ─── Screen ───────────────────────────────────────────────────────────────────

@Composable
fun ShoppingListScreen(
    onBack: () -> Unit = {},
    shoppingListState: List<RecipeShoppingUI> = emptyList(),
    onRecipeImageClick: (String) -> Unit = {},
    toggleRecipeExpanded: (String) -> Unit = {},
    toggleIngredientChecked: (String, String) -> Unit = { _, _  -> },
    clearSelectedIngredients: () -> Unit = {},
    removeRecipeFromShoppingList: (String) -> Unit = {}
) {

    val anyChecked = shoppingListState.any { r -> r.checkedIngredients.any { it.value } }

    Scaffold(
        topBar = {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .height(56.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        painter = painterResource(id = R.drawable.arrow_icon),
                        contentDescription = "Back",
                        tint = ColorOrangeStart,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Text(
                    text = "Love 4 cooking",
                    color = ColorBrown,
                    fontFamily = JakartaPlusSans,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
        },
        containerColor = BackgroundPink
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(BackgroundPink)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {

                Text(
                    text = "Your shopping list",
                    color = ColorBrown,
                    fontFamily = JakartaPlusSans,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 32.sp,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
                )

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {

                    if (shoppingListState.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier.fillMaxWidth().padding(top = 64.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("🍽", fontSize = 48.sp)
                                    Spacer(Modifier.height(12.dp))
                                    Text(
                                        "No recipes added yet",
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 16.sp,
                                        color = OnSurface,
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        "Click on a recipe and scroll down to the ingredients list",
                                        fontSize = 13.sp,
                                        color = Muted,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(horizontal = 16.dp)
                                    )
                                }
                            }
                        }
                    } else {
                        items(shoppingListState, key = { it.recipeId }) { recipe ->
                            RecipeGroupCard(
                                recipe = recipe,
                                onRecipeImageClick = onRecipeImageClick,
                                onToggleExpand = {
                                    toggleRecipeExpanded(recipe.recipeId)
                                },
                                onToggleIngredient = { ingredientId ->
                                    toggleIngredientChecked(recipe.recipeId, ingredientId)
                                },
                                onRemoveRecipe = {
                                    removeRecipeFromShoppingList(recipe.recipeId)
                                }
                            )
                        }
                        // Extra space for the button
                        item { Spacer(modifier = Modifier.height(100.dp)) }
                    }
                }
            }

            // Floating Action Button at bottom
            AnimatedVisibility(
                visible = anyChecked,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(24.dp)
            ) {
                Button(
                    onClick = { clearSelectedIngredients() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp),
                    shape = RoundedCornerShape(32.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(GradientOrange),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Remove ingredients",
                            color = Color.White,
                            fontFamily = JakartaPlusSans,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RecipeGroupCard(
    recipe: RecipeShoppingUI,
    onRecipeImageClick: (String) -> Unit = {},
    onToggleExpand: () -> Unit,
    onToggleIngredient: (String) -> Unit,
    onRemoveRecipe: () -> Unit
) {
    val rotationState by animateFloatAsState(targetValue = if (recipe.isExpanded) 180f else 0f, label = "rotation")

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(40.dp),
        colors = CardDefaults.cardColors(containerColor = ColorCardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AsyncImage(
                    model = recipe.imageURL,
                    contentDescription = null,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .clickable { onRecipeImageClick(recipe.recipeId) },
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(id = R.drawable.recipie_card_placeholder),
                    error = painterResource(id = R.drawable.recipie_card_placeholder)
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = recipe.recipeName,
                        color = ColorBrown,
                        fontFamily = JakartaPlusSans,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onToggleExpand() },
                        lineHeight = 22.sp
                    )
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint = ColorBrown,
                        modifier = Modifier
                            .rotate(rotationState)
                            .clickable { onToggleExpand() }
                    )

                    IconButton(onClick = onRemoveRecipe) {
                        Icon(
                            imageVector = Icons.Default.DeleteOutline,
                            contentDescription = "Remove recipe",
                            tint = ColorCardBg,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(6.dp)
                                .background(ColorOrangeStart, CircleShape)
                        )
                    }
                }


            }

            AnimatedVisibility(visible = recipe.isExpanded) {
                Column(
                    modifier = Modifier.padding(top = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    recipe.ingredients.forEach { ingredient ->
                        val isChecked = recipe.checkedIngredients[ingredient.id] ?: false
                        IngredientRow(
                            ingredient = ingredient,
                            isChecked = isChecked,
                            onClick = { onToggleIngredient(ingredient.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun IngredientRow(
    ingredient: IngredientUI,
    isChecked: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(ColorItemBg)
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = ingredient.name,
                color = ColorBrown,
                fontFamily = JakartaPlusSans,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (ingredient.quantity > 0) {
                    Text(
                        text = ingredient.quantity.toString(),
                        color = ColorMutedText,
                        fontFamily = JakartaPlusSans,
                        fontSize = 14.sp
                    )
                    Text(
                        text = ingredient.unitMeasure,
                        color = ColorMutedText,
                        fontFamily = JakartaPlusSans,
                        fontSize = 14.sp
                    )
                }
                
                // Custom Circular Checkbox
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(if (isChecked) ColorOrangeStart else Color.Transparent)
                        .border(1.dp, if (isChecked) ColorOrangeStart else ColorMutedText.copy(alpha = 0.3f), CircleShape)
                )
            }
        }
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ShoppingListScreenPreview() {
    Lab2_g10_madTheme {
        val recipes = listOf(
            RecipeShoppingUI(
                recipeId = "1",
                recipeName = "Recipe 1",
                imageURL = "https://picsum.photos/200/300",
                ingredients = listOf(
                    IngredientUI(id = "1", name = "Ingredient 1", quantity = 2, unitMeasure = "g"),
                    IngredientUI(id = "2", name = "Ingredient 2", quantity = 1, unitMeasure = "ml")
                ),
                checkedIngredients = mutableMapOf("1" to true, "2" to false)
            ),
            RecipeShoppingUI(
                recipeId = "2",
                recipeName = "Recipe 2",
                imageURL = "https://picsum.photos/300/400",
                isExpanded = true,
                ingredients = listOf(
                    IngredientUI(id = "1", name = "Ingredient 1", quantity = 2, unitMeasure = "pcs"),
                    IngredientUI(id = "2", name = "Ingredient 2", quantity = 1, unitMeasure = "g")
                ),
                checkedIngredients = mutableMapOf("1" to true, "2" to false)
            ),
        )

        ShoppingListScreen(
            shoppingListState = recipes,
        )

    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ShoppingListScreenPreview2() {
    Lab2_g10_madTheme {
        val recipes: List<RecipeShoppingUI> = emptyList()

        ShoppingListScreen(
            shoppingListState = recipes,
        )

    }
}
