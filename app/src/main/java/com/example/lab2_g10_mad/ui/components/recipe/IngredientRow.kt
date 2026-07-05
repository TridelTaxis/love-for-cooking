package com.example.lab2_g10_mad.ui.components.recipe

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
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
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor

@Composable
fun IngredientRow(name: String, quantity: String, unitMeasure: String = "g") {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically) {
        Column(
            modifier = Modifier
                .weight(0.70f)
                .padding(start = 8.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                color = PrimaryTextColor,
            )
        }

        Column(
            modifier = Modifier
//                .weight(0.15f)
                .padding(start = 8.dp),
            horizontalAlignment = Alignment.End) {
            Text(
                text = quantity,
                color = PrimaryTextColor
            )
        }
        Column(
            modifier = Modifier
//                .weight(0.10f)
                .padding(start = 8.dp),
            horizontalAlignment = Alignment.Start) {
            Text(
                text = unitMeasure,
                color = PrimaryTextColor,
            )
        }


    }
}

@Preview (showBackground = true)
@Composable
fun IngredientRowPreview() {
    IngredientRow("Arborio Rice", "300", "g")
}