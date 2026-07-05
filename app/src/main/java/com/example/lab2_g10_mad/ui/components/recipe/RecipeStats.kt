package com.example.lab2_g10_mad.ui.components.recipe

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab2_g10_mad.ui.model.RecipeStatsData
import com.example.lab2_g10_mad.ui.components.chip.RecipeStatsChip


@Composable
fun RecipeStats(recipeS: RecipeStatsData) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
        .fillMaxWidth()
    ) {
        Row(modifier = Modifier
            .padding(bottom = 12.dp)
            .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.weight(0.5f)
            ) {
                RecipeStatsChip(
                    icon = Icons.Default.AddCircle,
                    label = "Prep Time",
                    value = recipeS.prepTime)
            }
            Column(modifier = Modifier
                .padding(start = 8.dp)
                .weight(0.5f)
            ) {
                RecipeStatsChip(icon = Icons.Default.Person,
                    label = "Servings",
                    value = recipeS.servings)
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(0.5f)) {
                RecipeStatsChip(
                    icon = Icons.Default.Info,
                    label = "Difficulty",
                    value = recipeS.difficulty)
            }
            Column(modifier = Modifier
                .padding(start = 8.dp)
                .weight(0.5f)
                ) {
                RecipeStatsChip(
                    icon = Icons.Default.ShoppingCart,
                    label = "Cost",
                    value = recipeS.cost)
            }
        }
    }
}



@Preview
@Composable
fun RecipeStatsPreview() {
    val recipeStats = RecipeStatsData(
        prepTime = "45 min",
        servings = "2",
        difficulty = "Easy",
        cost = "$5"
    )
    RecipeStats(recipeStats)
}