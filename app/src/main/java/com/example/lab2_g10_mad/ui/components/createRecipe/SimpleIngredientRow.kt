package com.example.lab2_g10_mad.ui.components.createRecipe

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.model.IngredientUI
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor

@Composable
fun SimpleIngredientRow(
    ingredientUI: IngredientUI,
//    onNameChange: (String) -> Unit,
    onQuantityChange: (String) -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(BackgroundPink)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
//        BasicTextField(
//            value = ingredientUI.name,
//            onValueChange = {  },
//            textStyle = TextStyle(color = PrimaryTextColor, fontSize = 16.sp, fontWeight = FontWeight.Bold),
//            modifier = Modifier.weight(1f),
//            decorationBox = { innerTextField ->
//                if (ingredientUI.name.isEmpty()) {
//                    Text(text = "Ingredient", color = Color(0xFFAAAAAA), fontSize = 14.sp)
//                }
//                innerTextField()
//            }
//        )
        Text(
            text = ingredientUI.name,
            color = PrimaryTextColor,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        BasicTextField(
            value = ingredientUI.quantity.toString(),
            onValueChange = onQuantityChange,
            textStyle = TextStyle(color = PrimaryTextColor, fontSize = 16.sp, fontWeight = FontWeight.Bold),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.size(80.dp, 24.dp),
            decorationBox = { innerTextField ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (ingredientUI.quantity == 0) {
                        Text(text = "0", color = Color.Gray, fontSize = 16.sp)
                    } else {
                        innerTextField()
                    }
                }
            }
        )
        Text(
            text = ingredientUI.unitMeasure,
            color = SecondaryTextColor,
            fontSize = 14.sp,
            modifier = Modifier.padding(end = 16.dp)
        )
        IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
            Icon(
                imageVector = Icons.Default.Clear,
                contentDescription = "Delete",
                tint = FourthTextcolor,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SimpleIngredientRowPreview() {
    SimpleIngredientRow(
        ingredientUI = IngredientUI(
            id = "",
            name = "Tomato Sauce",
            imageURL = "",
            description = "",
            isSelected = false,
            quantity = 0,
            unitMeasure = "ml"
        ),
//        onNameChange = {},
        onQuantityChange = {},
        onDelete = {}
    )
}