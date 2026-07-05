package com.example.lab2_g10_mad.ui.components.recipe

import androidx.biometric.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.components.buttons.AddToShoppingListButton
import com.example.lab2_g10_mad.ui.components.buttons.ShoppingListButton
import com.example.lab2_g10_mad.ui.model.IngredientUI
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor


@Composable
fun IngredientSection(
    ingredientUIWithQuantities: List<IngredientUI>,
    isRecipeInShoppingList: Boolean = false,
    onAddToShoppingList: () -> Unit = {},
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.padding(bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
//                Column {
//                    Icon(
//                        painter = painterResource(id = com.example.lab2_g10_mad.R.drawable.fork_knife_icon),
//                        contentDescription = null,
//                        tint = FourthTextcolor,
//                        modifier = Modifier.size(20.dp)
//                    )
//                }

                Column(modifier = Modifier.padding(start = 4.dp)) {
                    Text(
                        text = "Ingredients",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 24.sp,
                        color = PrimaryTextColor,
                        textAlign = TextAlign.Start
                    )
                }
            }

            ingredientUIWithQuantities.forEach { ingredient ->
                Row(
                    modifier = Modifier.padding(start = 4.dp, bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    IngredientRow(ingredient.name, ingredient.quantity.toString(), ingredient.unitMeasure)
                }
            }

            Row(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .align(Alignment.CenterHorizontally),
            ) {
                AddToShoppingListButton(
                    onClick = onAddToShoppingList,
                    isEnabled = !isRecipeInShoppingList
                )
            }
        }
    }
}

@Preview
@Composable
fun IngredientSectionPreview() {
    val ingredients = listOf(
        IngredientUI(
            id = "1",
            name = "Ingredient 1",
            imageURL = "",
            description = "Description 1",
            isSelected = false,
            quantity = 2,
            unitMeasure = "g"
        ),
        IngredientUI(
            id = "2",
            name = "Ingredient 2",
            imageURL = "",
            description = "Description 2",
            isSelected = false,
            quantity = 1,
            unitMeasure = "ml"
        ),
        IngredientUI(
            id = "3",
            name = "Ingredient 3",
            imageURL = "",
            description = "Description 3",
            isSelected = false,
            quantity = 3,
            unitMeasure = "pcs"
        )
    )
    IngredientSection(
        ingredientUIWithQuantities = ingredients,
        isRecipeInShoppingList = false,
        onAddToShoppingList = {}
    )
}

@Preview
@Composable
fun IngredientSectionPreview2() {
    val ingredients = listOf(
        IngredientUI(
            id = "1",
            name = "Ingredient 1",
            imageURL = "",
            description = "Description 1",
            isSelected = false,
            quantity = 2,
            unitMeasure = "g"
        ),
        IngredientUI(
            id = "2",
            name = "Ingredient 2",
            imageURL = "",
            description = "Description 2",
            isSelected = false,
            quantity = 1,
            unitMeasure = "ml"
        ),
        IngredientUI(
            id = "3",
            name = "Ingredient 3",
            imageURL = "",
            description = "Description 3",
            isSelected = false,
            quantity = 3,
            unitMeasure = "pcs"
        )
    )
    IngredientSection(
        ingredientUIWithQuantities = ingredients,
        isRecipeInShoppingList = true,
        onAddToShoppingList = {}
    )
}