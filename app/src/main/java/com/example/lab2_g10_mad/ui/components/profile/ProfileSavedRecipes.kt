package com.example.lab2_g10_mad.ui.components.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.lab2_g10_mad.ui.components.card.CompactedRecipeCard
import com.example.lab2_g10_mad.ui.components.titles.PrimaryText
import com.example.lab2_g10_mad.ui.components.titles.SecondaryText
import com.example.lab2_g10_mad.ui.components.titles.Title
import com.example.lab2_g10_mad.ui.model.RecipeCard
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor

@Composable
fun ProfileSavedRecipes(
    recipeCards: List<RecipeCard>,
    onClickRecipe: (String) -> Unit = {},
    onClickViewAll: () -> Unit = {}
){
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Title(
                text = "Saved recipes",
                size = 25.sp,
                textAlign = TextAlign.Left
            )
            if(recipeCards.isNotEmpty()){
                TextButton(
                    onClick = onClickViewAll,
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(
                            8.dp,
                            Alignment.CenterHorizontally
                        )
                    ) {
                        SecondaryText("View all")
                        Icon(
                            modifier = Modifier.size(20.dp),
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "View all creations",
                            tint = FourthTextcolor
                        )
                    }
                }
            }
        }
        if(recipeCards.isNotEmpty()){
            Column(
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ){
                recipeCards.forEach {recipeCard ->
                    CompactedRecipeCard(
                        recipeName = recipeCard.recipeName,
                        difficulty = recipeCard.difficulty,
                        prepTime = recipeCard.prepTime,
                        isSaved = recipeCard.isSaved,
                        imageURL = recipeCard.imageURL,
                        onClickRecipe = {
                            onClickRecipe(recipeCard.id)
                        }
                    )
                }
            }
        }
        else{
            PrimaryText(
                text = "At the moment the list is empty, go save something new !",
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun ProfileSavedRecipesPreview(){

}
