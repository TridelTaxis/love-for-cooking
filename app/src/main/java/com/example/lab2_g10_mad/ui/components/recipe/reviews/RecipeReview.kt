package com.example.lab2_g10_mad.ui.components.recipe.reviews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.ui.components.editView.ProfileImage
import com.example.lab2_g10_mad.ui.model.ReviewUI
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor


@Composable
fun RecipeReview(reviewUI: ReviewUI) {

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 8.dp)
                                    .fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(start = 8.dp)) {
                    ProfileImage(imageURL = "", modifier = Modifier.size(60.dp))
                }

                Column(
                    modifier = Modifier.padding(horizontal = 8.dp)
                ) {
                    Text(
                        text = reviewUI.authorName,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryTextColor
                    )
                    Text(
                        text = reviewUI.authorTag,
                        color = SecondaryTextColor.copy(alpha = 0.5f),
                        fontSize = 10.sp
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End,
                ) {
                    if (reviewUI.score in 1..5) {
                        repeat(reviewUI.score) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = Color(0xFFFFB300),
                            )
                        }
                    }

                }
            }
            if (reviewUI.description.isNotBlank()) {
                Row(
                    modifier = Modifier.padding(8.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = reviewUI.description,
                        color = SecondaryTextColor,
                        )
                }
            }

            if(reviewUI.photoList.isNotEmpty()) {
                Row(
                    modifier = Modifier.padding(8.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    for (photo in reviewUI.photoList) {
                        if (photo.isNotBlank()) {
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1.5f),
                                shape = RoundedCornerShape(24.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                            ) {
                                AsyncImage(
                                    model = photo,
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }

        }
    }

}

@Preview
@Composable
fun RecipeReviewPreview() {

    val reviewUI = ReviewUI(
        authorName = "Elena Rossi",
        authorTag = "HOME CHEF",
        description = "Authentic and delicious. The tip about the residual heat changed my life—no more scrambled eggs",
        score = 5,
        photoList = listOf("https://images.unsplash.com/photo-1579871494447-9811cf80d66c")
    )

    RecipeReview(reviewUI)
}