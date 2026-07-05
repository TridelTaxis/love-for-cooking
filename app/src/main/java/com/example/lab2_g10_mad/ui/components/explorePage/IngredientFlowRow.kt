package com.example.lab2_g10_mad.ui.components.explorePage

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun IngredientFlowRow(
    selectedIngredients: List<String>,
    onRemove: (String) -> Unit,
    onAddMore: () -> Unit
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        selectedIngredients.forEach { ingredient ->
            Surface(
                color = FourthTextcolor,
                shape = RoundedCornerShape(20.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(ingredient, color = Color.White, fontSize = 14.sp)
                    Icon(
                        Icons.Default.Close,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp).padding(start = 4.dp).clickable { onRemove(ingredient) },
                        tint = Color.White
                    )
                }
            }
        }
        // Tasto More +
        OutlinedButton(
            onClick = onAddMore,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, FourthTextcolor),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text("More +", color = FourthTextcolor, fontSize = 14.sp)
        }
    }
}
