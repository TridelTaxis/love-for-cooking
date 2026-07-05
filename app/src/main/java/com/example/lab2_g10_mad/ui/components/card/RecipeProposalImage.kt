package com.example.lab2_g10_mad.ui.components.card

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.R
import androidx.compose.ui.layout.ContentScale

@Composable
fun RecipeProposalImage(imageURL: String = "") {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        AsyncImage(
            model = imageURL,
            contentDescription = "Recipe photo",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth(),
            error = painterResource(R.drawable.recipie_card_placeholder),
            placeholder = painterResource(R.drawable.recipie_card_placeholder)
        )
    }
}
@Preview(showBackground = true)
@Composable
fun RecipeProposalImagePreview() {
    RecipeProposalImage()
}