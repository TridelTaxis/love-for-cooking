package com.example.lab2_g10_mad.ui.components.editView

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.`interface`.SelectableItem
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor

@Composable
fun SelectableChip(
    label: SelectableItem,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50.dp))
            .background(FourthTextcolor)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label.name, // Ora legge correttamente la proprietà dell'interfaccia
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Remove ${label.name}",
            tint = Color.White,
            modifier = Modifier
                .size(16.dp) // Leggermente più grande per facilitare il click
                .clickable { onRemove() }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SelectableChipPreview() {
    val mockItem = object : SelectableItem {
        override val id: String = "1"
        override val name: String = "Japanese"
    }

    SelectableChip(
        label = mockItem,
        onRemove = {}
    )
}