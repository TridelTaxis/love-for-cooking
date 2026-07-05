package com.example.lab2_g10_mad.ui.screens.exploreScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.components.createRecipe.CuisineCheckItem
import com.example.lab2_g10_mad.ui.components.editView.ChipGroup
import com.example.lab2_g10_mad.ui.components.editView.DietaryNeedItem
import com.example.lab2_g10_mad.ui.components.editView.EditHeader
import com.example.lab2_g10_mad.ui.`interface`.SelectableItem
import com.example.lab2_g10_mad.ui.model.CostRangeUI
import com.example.lab2_g10_mad.ui.model.CourseTypeUI
import com.example.lab2_g10_mad.ui.model.CuisineUI
import com.example.lab2_g10_mad.ui.model.DietaryNeedUI
import com.example.lab2_g10_mad.ui.model.DifficultyUI
import com.example.lab2_g10_mad.ui.model.IngredientUI
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.Lab2_g10_madTheme
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor
import com.example.lab2_g10_mad.ui.viewmodel.ExploreUiState
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.text.style.TextAlign
import com.example.lab2_g10_mad.ui.components.titles.Title
import com.example.lab2_g10_mad.ui.viewmodel.EditorMode

private val Primary   = Color(0xFFE05C2A)
private val OnSurface = Color(0xFF1C1C1C)
private val Muted     = Color(0xFF9E9E9E)

@Composable
fun ExploreScreen(
    onNavigateToResults: () -> Unit = {},
    onNavigateToCuisineSelector: () -> Unit = {},
    onNavigateToIngredientSelector: () -> Unit = {},
    selectedCuisines: List<CuisineUI> = emptyList(),
    selectedIngredients: List<IngredientUI> = emptyList(),
    selectableDietaryNeed: List<DietaryNeedUI> = emptyList(),
    state: ExploreUiState = ExploreUiState(),
    onSearchQueryChanged: (String) -> Unit = {},
    onSearchActivated: () -> Unit = {},
    onRemoveCuisineChip: (SelectableItem) -> Unit = {},
    onRemoveIngredientChip: (SelectableItem) -> Unit = {},
    onToggleDietaryNeed: (String) -> Unit = {},
    onCostSelected: (CostRangeUI) -> Unit = {},
    onDifficultySelected: (DifficultyUI) -> Unit = {},
    onCourseSelected: (CourseTypeUI?) -> Unit = {},
    onResetFilters: () -> Unit = {},
    onErrorDismissed: () -> Unit = {}
) {
    Scaffold(
        containerColor = BackgroundPink,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BackgroundPink)
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                ShowRecipesButton(
                    isLoading = state.isLoadingRecipes,
                    onClick = onNavigateToResults,
                )
                Spacer(Modifier.height(4.dp))
                TextButton(
                    onClick = onResetFilters,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Reset filters", color = Muted)
                }
            }
        }
    ) { padding ->
        if (state.isLoadingFilters) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Primary)
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(
                bottom = 8.dp,
                start = 20.dp,
                end = 20.dp
            ),
        ) {
            item { ExploreHeader() }


            item {
                Title(
                    text =  "Explore new recipes",
                    textAlign = TextAlign.Start,
                    modifier = Modifier
                        .padding(top = 30.dp)
                        .fillMaxWidth()
                )
                ExploreSearchBar(
                    query = state.searchQuery,
                    onQueryChange = onSearchQueryChanged,
                    onSearchFocused = {
                        onSearchActivated()   // 1. resetta i filtri a bottone
                        onNavigateToResults() // 2. poi naviga ai risultati
                    },
                    itemToSearch = "a recipe",
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                EditHeader(title = "INGREDIENTS")
                Spacer(modifier = Modifier.height(15.dp))
                ChipGroup(
                    chips = selectedIngredients,
                    onRemoveChip = onRemoveIngredientChip,
                    onMoreClick = onNavigateToIngredientSelector,
                    buttonLabel = "Add more ingredient"
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                EditHeader(title = "CUISINE TYPES")
                Spacer(modifier = Modifier.height(15.dp))
                ChipGroup(
                    chips = selectedCuisines,
                    onRemoveChip = onRemoveCuisineChip,
                    onMoreClick = onNavigateToCuisineSelector,
                    buttonLabel = "Add more cuisine type"

                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    EditHeader(
                        title = "DIETARY NEEDS",
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "Select multiple",
                        fontSize = 12.sp,
                        color = PrimaryTextColor.copy(alpha = 0.5f)
                    )
                }
                Spacer(modifier = Modifier.height(15.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    selectableDietaryNeed.forEach { dietaryNeed ->
                        DietaryNeedItem(
                            label = dietaryNeed.name,
                            icon = dietaryNeed.icon,
                            isChecked = state.committedDietaryNeedIds.contains(dietaryNeed.id),
                            onCheckedChange = {
                                onToggleDietaryNeed(dietaryNeed.id)
                            }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                EditHeader(title = "COST RANGE")
                Spacer(modifier = Modifier.height(15.dp))
                CostRangeSelector(
                    selected = state.selectedCostRange,
                    onSelect = onCostSelected
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                EditHeader(title = "DIFFICULTY")
                Spacer(modifier = Modifier.height(15.dp))
                DifficultySelector(
                    selected = state.difficulty,
                    onSelect = onDifficultySelected,
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                EditHeader(title = "BROWSE COURSES")
                Spacer(modifier = Modifier.height(15.dp))
                BrowseCourses(
                    selectedCourse = state.selectedCourse,
                    onCourseSelected = onCourseSelected,
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        state.errorMessage?.let { msg ->
            Snackbar(
                modifier = Modifier.padding(16.dp),
                action = { TextButton(onClick = onErrorDismissed) { Text("OK") } },
            ) { Text(msg) }
        }
    }
}

@Composable
private fun CostRangeSelector(
    selected: CostRangeUI?,
    onSelect: (CostRangeUI) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        CostRangeUI.entries.forEach { range ->
            CuisineCheckItem(
                label = range.label,
                isSelected = selected == range,
                onToggle = { onSelect(range) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun DifficultySelector(
    selected: DifficultyUI?,
    onSelect: (DifficultyUI) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        DifficultyUI.entries.forEach { diff ->
            CuisineCheckItem(
                label = diff.label,
                isSelected = diff == selected,
                onToggle = { onSelect(diff) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun BrowseCourses(
    selectedCourse: CourseTypeUI?,
    onCourseSelected: (CourseTypeUI?) -> Unit
) {
    val courseEmojis = mapOf(
        CourseTypeUI.APPETIZER   to "🥗",
        CourseTypeUI.MAIN_COURSE to "🍝",
        CourseTypeUI.SIDE        to "🥦",
        CourseTypeUI.DESSERT     to "🍰",
    )
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        CourseTypeUI.entries.forEach { course ->
            val isSelected = course == selectedCourse
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (isSelected) FourthTextcolor else Color.White)
                    .border(
                        width = if (isSelected) 1.5.dp else 0.dp,
                        color = if (isSelected) FourthTextcolor else Color.Transparent,
                        shape = RoundedCornerShape(12.dp),
                    )
                    .clickable { onCourseSelected(if (isSelected) null else course) }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Primary.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(courseEmojis[course] ?: "🍽", fontSize = 20.sp)
                }
                Text(
                    course.label,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = if (isSelected) Color.White else PrimaryTextColor
                )
            }
        }
    }
}

@Composable
private fun ExploreHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(0.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Love 4 cooking",
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
            color = FourthTextcolor,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ExploreSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearchFocused: () -> Unit,
    itemToSearch: String = "a recipe or @user",
    modifier: Modifier = Modifier.offset(y = (-16).dp)

) {
    var textFieldValue by remember(query) {
        mutableStateOf(TextFieldValue(query, TextRange(query.length)))
    }

    SearchBar(
        inputField = {
            SearchBarDefaults.InputField(
                query = textFieldValue.text,
                onQueryChange = { newText ->
                    textFieldValue = TextFieldValue(newText, TextRange(newText.length))
                    onQueryChange(newText)
                },
                onSearch = { onSearchFocused() },
                expanded = false,
                onExpandedChange = { if (it) onSearchFocused() },
                placeholder = {
                    Text("Search for $itemToSearch", color = PrimaryTextColor, fontSize = 14.sp)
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
        expanded = false,
        onExpandedChange = { if (it) onSearchFocused() },
        modifier = modifier.fillMaxWidth(),
        colors = SearchBarDefaults.colors(
            containerColor = BackgroundPink,
            dividerColor = Color.Transparent,
        ),
    ) {}
}

@Composable
private fun ShowRecipesButton(isLoading: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = !isLoading,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(28.dp),
        colors = ButtonDefaults.buttonColors(containerColor = FourthTextcolor),
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color = Color.White,
                modifier = Modifier.size(20.dp),
                strokeWidth = 2.dp
            )
        } else {
            Text("Show recipes →", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, )
@Composable
private fun ExploreScreenPreview() {
    Lab2_g10_madTheme {
        ExploreScreen()
    }
}