package com.example.lab2_g10_mad.ui.screens.exploreScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.components.explorePage.RecipeCardComponent
import com.example.lab2_g10_mad.ui.model.CuisineUI
import com.example.lab2_g10_mad.ui.model.DietaryNeedUI
import com.example.lab2_g10_mad.ui.model.DifficultyUI
import com.example.lab2_g10_mad.ui.model.IngredientUI
import com.example.lab2_g10_mad.ui.model.RecipeCard
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.Lab2_g10_madTheme
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor
import com.example.lab2_g10_mad.ui.viewmodel.ExploreUiState

private val Primary   = Color(0xFFE05C2A)
private val Muted     = Color(0xFF9E9E9E)
private val Surface   = Color(0xFFFAF9F7)
private val OnSurface = Color(0xFF1C1C1C)


@Composable
fun ExploreResultsScreen(
    onBack: () -> Unit,
    onRecipeClick: (String) -> Unit = {},
    selectedDietaryNeeds: List<DietaryNeedUI>,
    selectedCuisines: List<CuisineUI>,
    selectedIngredients: List<IngredientUI>,
    state: ExploreUiState,
    recipes: List<RecipeCard>,
    onSearchChanged: (String) -> Unit,
    onRemoveCuisine: (String) -> Unit,
    onRemoveIngredient: (String) -> Unit,
    onRemoveDiet: (String) -> Unit,
    onClearAll: () -> Unit,

) {
    Scaffold(
        containerColor = BackgroundPink,
        topBar = {
            ResultsTopBar(
                query        = state.searchQuery,
                onQueryChange = onSearchChanged,
                resultCount  = recipes.size,
                onBack       = onBack,
                requestFocus = state.searchQuery.isEmpty(),
            )
        },
    ) { padding ->

        if (state.isLoadingRecipes) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Primary)
            }
            return@Scaffold
        }

        val activeFilters = emptyList<FilterChipData>()

            /*
            buildList {
            selectedCuisines.forEach{ cuisine ->
                add(FilterChipData(
                    id = cuisine.id, label = cuisine.name, type = FilterType.CUISINE)
                )
            }
            selectedIngredients.forEach{ ingredient ->
                add(FilterChipData(
                    id = ingredient.id, label = ingredient.name, type = FilterType.INGREDIENT)
                )
            }
            selectedDietaryNeeds
                .forEach{ dietaryNeed ->
                    add(FilterChipData(
                        id = dietaryNeed.id, label =dietaryNeed.name, type = FilterType.DIET)
                    )
                }
            state.difficulty?.let { add(FilterChipData(label = it.label, type = FilterType.DIFFICULTY)) }
            state.selectedCourse?.let { add(FilterChipData(label = it.label, type = FilterType.COURSE)) }
        }

             */

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (activeFilters.isNotEmpty()) {
                item {
                    ActiveFiltersRow(
                        filters    = activeFilters,
                        onRemove   = { chip ->
                            when (chip.type) {
                                FilterType.CUISINE     -> onRemoveCuisine(chip.id)
                                FilterType.INGREDIENT  -> onRemoveIngredient(chip.id)
                                FilterType.DIET        -> onRemoveDiet(chip.id)
                                FilterType.DIFFICULTY,
                                FilterType.COURSE      -> onClearAll()
                            }
                        },
                        onClearAll = onClearAll,
                    )
                }
            }

            if (recipes.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(top = 64.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🍽", fontSize = 48.sp)
                            Spacer(Modifier.height(12.dp))
                            Text(
                                "No recipes found",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp,
                                color = OnSurface,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Try adjusting your filters",
                                fontSize = 13.sp,
                                color = Muted,
                            )
                        }
                    }
                }
            } else {
                items(recipes, key = { it.id }) { recipe ->
                    RecipeCardComponent(recipe = recipe, onClick = onRecipeClick)
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ResultsTopBar(
    query: String,
    onQueryChange: (String) -> Unit,
    resultCount: Int,
    onBack: () -> Unit,
    requestFocus: Boolean = false,
) {
    var textFieldValue by remember(query) {
        mutableStateOf(TextFieldValue(query, TextRange(query.length)))
    }

    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(requestFocus) {
        if (requestFocus) focusRequester.requestFocus()
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = OnSurface)
            }
            Text("$resultCount recipes found", fontSize = 13.sp, color = Muted)
        }

        SearchBar(
            inputField = {
                SearchBarDefaults.InputField(
                    query            = textFieldValue.text,
                    onQueryChange    = { newText ->
                        textFieldValue = TextFieldValue(newText, TextRange(newText.length))
                        onQueryChange(newText)
                    },
                    onSearch         = {},
                    expanded         = false,
                    onExpandedChange = {},
                    placeholder      = {
                        Text("Search for a recipe", color = PrimaryTextColor, fontSize = 14.sp)
                    },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = null, tint = Muted)
                    },
                    trailingIcon = {
                        if (textFieldValue.text.isNotEmpty()) {
                            IconButton(onClick = {
                                textFieldValue = TextFieldValue("")
                                onQueryChange("")
                            }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear", tint = Muted)
                            }
                        }
                    },
                )
            },
            expanded         = false,
            onExpandedChange = {},
            modifier         = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp)
                .focusRequester(focusRequester),
            colors = SearchBarDefaults.colors(
                containerColor = BackgroundPink,
                dividerColor   = Color.Transparent,
            ),
        ) {}
    }
}


private enum class FilterType { CUISINE, INGREDIENT, DIET, DIFFICULTY, COURSE }
private data class FilterChipData(val id: String = "", val label: String, val type: FilterType)

@Composable
private fun ActiveFiltersRow(
    filters: List<FilterChipData>,
    onRemove: (FilterChipData) -> Unit,
    onClearAll: () -> Unit,
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                "Active filters",
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                color = OnSurface,
            )
            TextButton(onClick = onClearAll) {
                Text("Clear all", color = Primary, fontSize = 12.sp)
            }
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(filters) { chip ->
                InputChip(
                    selected = true,
                    onClick  = { onRemove(chip) },
                    label    = { Text(chip.label, fontSize = 12.sp) },
                    trailingIcon = {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = "Remove",
                            modifier = Modifier.size(14.dp),
                        )
                    },
                    colors = InputChipDefaults.inputChipColors(
                        selectedContainerColor    = FourthTextcolor,
                        selectedLabelColor        = Color.White,
                        selectedTrailingIconColor = Color.White,
                    ),
                    border = InputChipDefaults.inputChipBorder(
                        enabled = true, selected = true,
                        selectedBorderColor = FourthTextcolor, selectedBorderWidth = 1.dp,
                    ),
                )
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun ExploreResultsScreenPreview() {
    Lab2_g10_madTheme {
        ExploreResultsScreen(
            onBack = {},
            onRecipeClick = {},
            selectedDietaryNeeds = emptyList(),
            selectedCuisines = emptyList(),
            selectedIngredients = emptyList(),
            state = ExploreUiState(searchQuery = "Pasta"),
            recipes = listOf(
                RecipeCard(
                    id = "1",
                    recipeName = "Pasta alla Carbonara",
                    subTitle = "Italian",
                    rating = 4.5f,
                    difficulty = DifficultyUI.MEDIUM,
                    prepTime = 20,
                    imageURL = ""
                ),
                RecipeCard(
                    id = "2",
                    recipeName = "Sushi Roll",
                    subTitle = "Japanese",
                    rating = 4.8f,
                    difficulty = DifficultyUI.EASY,
                    prepTime = 45,
                    imageURL = ""
                )
            ),
            onSearchChanged = {},
            onRemoveCuisine = {},
            onRemoveIngredient = {},
            onRemoveDiet = {},
            onClearAll = {}
        )
    }
}