package com.example.lab2_g10_mad.ui.components.createRecipe

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor

@Composable
fun AddButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(48.dp),
        shape = RoundedCornerShape(50.dp),
        border = BorderStroke(1.5.dp, FourthTextcolor),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Color.Transparent,
            contentColor = FourthTextcolor
        )
    ) {
        Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = FourthTextcolor)
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = FourthTextcolor)
    }
}

@Preview(showBackground = true)
@Composable
fun AddButtonPreview() {
    AddButton(label = "Add new ingredient", onClick = {})
}