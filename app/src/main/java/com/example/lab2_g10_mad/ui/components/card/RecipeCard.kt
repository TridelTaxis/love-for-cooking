package com.example.lab2_g10_mad.ui.components.card

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.ui.components.titles.Title
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor

@Composable
fun RecipeCard(
    imageURL: String,
    recipeName: String,
    subtitle: String,
    rating: Float? = null,
    onClickRecipe: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .width(280.dp)
            .height(280.dp)
            .clickable(
                onClick = onClickRecipe
            ),
        shape = RoundedCornerShape(
            topStart = 32.dp,
            topEnd = 32.dp,
            bottomStart = 16.dp,
            bottomEnd = 16.dp
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(modifier = Modifier
            .fillMaxSize()) {
           AsyncImage(
               model = imageURL,
               contentDescription = "Recipe photo",
               error = painterResource(R.drawable.recipie_card_placeholder),
               placeholder = painterResource(R.drawable.recipie_card_placeholder)
           )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.35f)
                    .background(Color.White)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Title(
                    text = recipeName,
                    size = 18.sp
                )
                Text(text = subtitle, color = SecondaryTextColor, fontSize = 12.sp)
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
fun RecipeCardPreview() {
    RecipeCard(
        imageURL = "https://www.cookingclassy.com/wp-content/uploads/2019/01/creamy-tomato-pasta-1.jpg",
        recipeName = "Creamy tomato pasta",
        subtitle = "By John Doe",
        rating = 4.5f
    )
}