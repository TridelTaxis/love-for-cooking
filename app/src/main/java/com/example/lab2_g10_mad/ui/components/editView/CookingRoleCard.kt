package com.example.lab2_g10_mad.ui.components.editView


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor

@Composable
fun CookingRoleCard(
    icon: ImageVector,
    title: String,
    description: String,
    isSelected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (isSelected) FourthTextcolor else BackgroundPink
    val textColor = if (isSelected) Color.White else PrimaryTextColor
    val iconTint = if (isSelected) Color.White else FourthTextcolor

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundColor)
            .clickable { onSelect() }
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(24.dp)
        )
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = textColor
            )
            Text(
                text = description,
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal,
                color = textColor.copy(alpha = 0.8f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CookingRoleCardPreview() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        CookingRoleCard(
            icon = Icons.Outlined.Favorite,
            title = "Food Lover",
            description = "Here to explore and taste.",
            isSelected = false,
            onSelect = {}
        )
        CookingRoleCard(
            icon = Icons.Outlined.Favorite,
            title = "Content Creator",
            description = "Sharing my kitchen journey.",
            isSelected = true,
            onSelect = {}
        )
    }
}