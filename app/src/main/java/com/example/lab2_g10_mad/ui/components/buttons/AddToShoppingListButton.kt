package com.example.lab2_g10_mad.ui.components.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.PurpleGrey40
import com.example.lab2_g10_mad.ui.theme.PurpleGrey80

@Composable
fun AddToShoppingListButton(
    onClick: () -> Unit = {},
    isEnabled: Boolean = true
) {

    val disabledGradientBrush = Brush.horizontalGradient(
        colors = listOf(Color(0xFF382220),Color(0xFFC27F7F))
    )

    val enabledGradientBrush = Brush.horizontalGradient(
        colors = listOf(Color(0xFFD94F2B), Color(0xFFFF7851))
    )

    val gradientBrush = if (isEnabled) enabledGradientBrush else disabledGradientBrush


    Button(
        onClick = onClick,
        enabled = isEnabled,
        contentPadding = PaddingValues(),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .height(40.dp)
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth()
                .background(gradientBrush)
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (isEnabled) "Add ingredients to shopping list" else "Already in shopping list",
                    color = if (isEnabled) Color.White else Color.LightGray,
                    fontWeight = FontWeight.Bold,
//                    fontSize = 12.sp,
                )
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Cart",
                    tint = if (isEnabled) Color.White else Color.LightGray,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .height(20.dp)
                )
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
fun AddToShoppingListButtonEnabledPreview() {
    var state by remember { mutableStateOf(true) }
    AddToShoppingListButton(
        onClick = { state = !state },
        isEnabled = state
    )
}

@Preview(showBackground = false)
@Composable
fun AddToShoppingListButtonDisabledPreview() {
    AddToShoppingListButton(
        onClick = {},
        isEnabled = false
    )
}