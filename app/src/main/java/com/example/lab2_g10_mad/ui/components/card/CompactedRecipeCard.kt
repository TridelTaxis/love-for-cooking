package com.example.lab2_g10_mad.ui.components.card


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.ui.components.titles.Title
import com.example.lab2_g10_mad.ui.model.DifficultyUI
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor

@Composable
fun CompactedRecipeCard(
    imageURL: String,
    recipeName: String,
    prepTime: Int,
    difficulty: DifficultyUI,
    isSaved: Boolean,
    onClickRecipe: () -> Unit = {}
){
    Card(
        colors = CardDefaults.cardColors(Color.White),
        shape = RoundedCornerShape(
            size = 6.dp
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
            .clickable(
                onClick = onClickRecipe
            )
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            AsyncImage(
                modifier = Modifier
                    .size(
                        width = 80.dp,
                        height = 80.dp
                    )
                    .clip(
                        shape = RoundedCornerShape(6.dp)
                    ),
                error = painterResource(R.drawable.recipie_card_placeholder),
                model = imageURL,
                placeholder = painterResource(R.drawable.recipie_card_placeholder),
                contentDescription = "Spaghetti alla carbonara",
                contentScale = ContentScale.Crop,
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Title(
                    text = recipeName,
                    size = 20.sp,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(
                            4.dp
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "\u2022",
                            color = SecondaryTextColor,
                            fontSize = 20.sp
                        )
                        Icon(
                            painter = painterResource(R.drawable.clock_icon),
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = SecondaryTextColor
                        )

                        Text(
                            text = "$prepTime mins",
                            fontSize = 18.sp,
                            color = SecondaryTextColor
                        )
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "\u2022",
                            color = SecondaryTextColor,
                            fontSize = 20.sp
                        )

                        Text(
                            text = difficulty.label,
                            fontSize = 18.sp,
                            color = SecondaryTextColor
                        )
                    }
                }
            }
        }
    }
}


@Composable
@Preview(showBackground = false)
fun CompactedRecipeCardPreview(){

}

