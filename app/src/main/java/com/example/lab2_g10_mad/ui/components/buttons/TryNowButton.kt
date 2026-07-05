package com.example.lab2_g10_mad.ui.components.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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

@Composable
fun TryNowButton(
    onClick: () -> Unit = {},
    enabled: Boolean = true
) {
    val enabledGradientBrush = Brush.horizontalGradient(
        colors = listOf(Color(0xFFAB2D00),Color(0xFFFF7851))
    )
    val disabledGradientBrush = Brush.horizontalGradient(
        colors = listOf(Color(0xFF382220),Color(0xFFC27F7F))
    )
    val gradientBrush = if (enabled) enabledGradientBrush else disabledGradientBrush

    Button(
        onClick = { if (enabled) onClick() },
        contentPadding = PaddingValues(),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        shape = RoundedCornerShape(28.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
    ) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(gradientBrush)
            .padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.padding(start = 8.dp)) {
                    if ( enabled ) {
                        Text(
                            text = "Add to Done list!",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    } else {
                        Text(
                            text = "Already in Done list!",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
fun TryNowButtonPreview() {
    var state by remember { mutableStateOf(true) }
    TryNowButton(
        onClick = { state = !state },
        enabled = state
    )
}

