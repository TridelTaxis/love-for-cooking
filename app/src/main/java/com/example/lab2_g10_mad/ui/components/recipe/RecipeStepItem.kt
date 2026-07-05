package com.example.lab2_g10_mad.ui.components.recipe

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor
import com.example.lab2_g10_mad.ui.theme.ThirdTextColor

@Composable
fun RecipeStepItem(stepNumber: String, description: String, image: String = "https://placeholdpicsum.dev/photo/id/964/600/400") {
    val stepNumberColor = Color(0xFFAB2D00).copy(0.2f)

    Column(modifier = Modifier.padding(vertical = 16.dp)) {

        Text(
            text = stepNumber,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 48.sp,
            color = stepNumberColor
        )

        Text(
            text = description,
            color = SecondaryTextColor,
            lineHeight = 24.sp,
            modifier = Modifier.padding(top = 8.dp)
        )

        if (image != "") {
            Card(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth()
                    .aspectRatio(1.5f),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
//                Image(
//                    painter = painterResource(id = image),
//                    contentDescription = null,
//                    contentScale = ContentScale.Crop,
//                    modifier = Modifier.fillMaxWidth()
//                )
                AsyncImage(
                    model = image,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecipeStepItemPreview() {
    val imageUrl =  "https://placeholdpicsum.dev/photo/id/954/600/400"
//    RecipeStepItem("01","Prepare the spaghetti ingredients", R.drawable.recipie_card_placeholder)
    RecipeStepItem("01","Prepare the spaghetti ingredients", imageUrl)
}