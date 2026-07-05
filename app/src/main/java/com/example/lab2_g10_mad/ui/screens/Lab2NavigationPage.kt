package com.example.lab2_g10_mad.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab2_g10_mad.ui.components.buttons.PrimaryButton

@Composable
fun Lab2NavigationPage(
    onOwnProfile: () -> Unit = {},
    onOtherProfile: () -> Unit = {},
    onRecipeDetail: () -> Unit = {},
    onCreateRecipe: () -> Unit = {},
    onEditRecipe: () -> Unit = {},
    onRemixRecipe: () -> Unit = {},
    onMyRecipes: () -> Unit = {},
    onRecipeList: () -> Unit = {},
)
{
    Scaffold(

    ) { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            PrimaryButton("GoToOwnProfile", onClick = onOwnProfile)
            PrimaryButton("GoToOtherProfile", onClick = onOtherProfile)
            PrimaryButton("View Recipe Detail", onClick = onRecipeDetail)
            PrimaryButton("Create New Recipe", onClick = onCreateRecipe)
            PrimaryButton("Edit Recipe", onClick = onEditRecipe)
            PrimaryButton("Remix Recipe", onClick = onRemixRecipe)
            PrimaryButton("My Recipes", onClick = onMyRecipes)
            PrimaryButton("Explore page", onClick = onRecipeList)

        }
    }
}

@Preview
@Composable
fun Lab2NavigationPagePreview() {
    Lab2NavigationPage()
}