package com.example.lab2_g10_mad.ui.components.recipe.reviews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Create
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
import com.example.lab2_g10_mad.ui.theme.Lab2_g10_madTheme
import com.example.lab2_g10_mad.ui.theme.ThirdTextColor

@Composable
fun WriteReviewButton(
    onClick: () -> Unit
) {
    val lightPink = Color(0xFFFFDAD8)

    Surface(
        onClick = onClick,
        color = lightPink,
        shape = RoundedCornerShape(28.dp),
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(vertical = 16.dp, horizontal = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Column {
                Icon(
                    imageVector = Icons.Outlined.Create,
                    contentDescription = null,
                    tint = ThirdTextColor,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(
                modifier = Modifier.padding(start = 16.dp)
            ) {
                Text(
                    text = "Tried the recipe? Write a Review!",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.sp,
                    color = ThirdTextColor
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WriteReviewButtonPreview() {
    Lab2_g10_madTheme {
        WriteReviewButton(onClick = {})
    }
}
