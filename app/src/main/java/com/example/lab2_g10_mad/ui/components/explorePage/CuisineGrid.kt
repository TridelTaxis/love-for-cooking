package com.example.lab2_g10_mad.ui.components.explorePage

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.BrownTextColor
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor

enum class CostRange(val label: String) {
    CHEAP("0-5€"),
    MEDIUM("5-10€"),
    EXPENSIVE("+10€"),
    ALL("All")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CuisineGrid(
    selectedCuisine: String,
    onCuisineSelected: (String) -> Unit
) {
    val cuisines = listOf("Italian", "Japanese", "Mexican", "Asian")

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        cuisines.forEach { cuisine ->
            val isSelected = cuisine == selectedCuisine

            Box(
                modifier = Modifier
                    .background(
                        color = if (isSelected) FourthTextcolor.copy(alpha = 0.1f) else Color.Transparent,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = if (isSelected) FourthTextcolor else Color.LightGray,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .clickable { onCuisineSelected(cuisine) }
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = cuisine,
                    color = if (isSelected) FourthTextcolor else BrownTextColor,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    fontSize = 14.sp
                )
            }
        }
    }
}
