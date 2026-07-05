package com.example.lab2_g10_mad.ui.components.profile

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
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
import com.example.lab2_g10_mad.ui.components.card.RecipeCard
import com.example.lab2_g10_mad.ui.components.explorePage.RecipeCardComponent
import com.example.lab2_g10_mad.ui.components.titles.PrimaryText
import com.example.lab2_g10_mad.ui.components.titles.SecondaryText
import com.example.lab2_g10_mad.ui.components.titles.Title
import com.example.lab2_g10_mad.ui.model.RecipeCard
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor


@Composable
fun ProfileCreations(
    recipeCards: List<RecipeCard>,
    isOwner: Boolean = true,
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
            if (isOwner) {
                Title(
                    text = "My creations",
                    size = 25.sp,
                    textAlign = TextAlign.Left
                )
            } else {
                Title(
                    text = "Profile creations",
                    size = 25.sp,
                    textAlign = TextAlign.Left
                )
            }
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
                            modifier = Modifier
                                .size(20.dp),
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "View all creations",
                            tint = FourthTextcolor
                        )
                    }
                }
            }
        }
        if (recipeCards.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(
                        rememberScrollState()
                    ),
                horizontalArrangement = Arrangement.spacedBy(25.dp)
            ) {
                recipeCards.forEach { recipeCard ->
                    RecipeCardComponent(
                        recipe = recipeCard,
                        // onClick = onClickRecipe,
                        onClick = { onClickRecipe(recipeCard.id) },
                        modifier = Modifier.width(250.dp)
                    )
                }
            }
        }
        else{
            PrimaryText(
                text = "At the moment the list is empty, post something new !",
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun ProfileCreationsPreview(){

}