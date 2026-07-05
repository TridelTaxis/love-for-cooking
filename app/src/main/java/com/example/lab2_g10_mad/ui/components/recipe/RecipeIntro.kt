package com.example.lab2_g10_mad.ui.components.recipe

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.components.editView.ProfileImage
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor
import com.example.lab2_g10_mad.ui.theme.ThirdTextColor

val Green = Color(0xFF8BC34A)
val Orange = Color(0xFFFF9800)
val Blue = Color(0xFF2196F3)

@Composable
fun RecipeProposalIntro(
    recipeTitle: String,
    recipeAuthor: String,
    recipeRating: Float,
    recipeReviewsCount: Int,
    recipeCuisineList: List<String>,
    courseType: String = "",
    dietaryNeeds: List<String> = emptyList(),
    onAuthorClick: () -> Unit = {},
    onImageClick: () -> Unit = {}
) {

    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 8.dp, vertical = 8.dp)) {
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (recipeCuisineList.isNotEmpty()) {
                recipeCuisineList.forEach { cuisine ->
                    if (cuisine.isNotBlank()) {
                        Surface(
                            color = Orange.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(text = cuisine, color = Orange,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
                        }
                    }
                }
            }
            if (courseType.isNotBlank()) {
                Surface(color = Blue.copy(alpha = 0.2f), shape = RoundedCornerShape(8.dp)) {
                    Text(text = courseType, color = Blue,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
                }
            }
            dietaryNeeds.forEach { need ->
                if (need.isNotBlank()) {
                    Surface(
                        color = Green.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = need, color = Green,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }

        Text(
            text = recipeTitle,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryTextColor,
            modifier = Modifier
                .padding(top = 12.dp, bottom = 6.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(bottom = 8.dp, end = 8.dp)
                .clickable { onAuthorClick() }
        ) {
            Column(modifier = Modifier.padding(start = 8.dp)) {
                ProfileImage(imageURL = "", modifier = Modifier.size(60.dp).padding(all = 2.dp))
            }

            Column(modifier = Modifier.padding(start = 8.dp, end = 8.dp)) {
                Text(
                    text = "Created by",
                    color = SecondaryTextColor.copy(alpha = 0.5f)
                )
                Text(
                    text = recipeAuthor,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryTextColor
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Column() {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color(0xFFFFB300),
                    modifier = Modifier.size(24.dp)
                )
            }

            Column() {
                Text(
                    text = "%.2f".format(recipeRating),
                    color = SecondaryTextColor,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(modifier = Modifier.padding(start = 8.dp)) {
                Text(
                    text = "($recipeReviewsCount reviews)",
                    color = ThirdTextColor
                )
            }

        }
    }
}


@Preview(showBackground = true)
@Composable
fun RecipeProposalIntroPreview() {

    val title: String = "Spaghetti alla Carbonara"
    val author: String = "Chef Marco Silvestri"
    val rating: Float = 4.8F
    val reviewsCount: Int = 123
    val cuisineList: List<String> = listOf("Italian", "Japanese")

    RecipeProposalIntro(
        recipeTitle = title,
        recipeAuthor = author,
        recipeRating = rating,
        recipeReviewsCount = reviewsCount,
        recipeCuisineList = cuisineList,
        courseType = "Main Course",
        dietaryNeeds = listOf("Vegan", "Vegetarian")
    )
}