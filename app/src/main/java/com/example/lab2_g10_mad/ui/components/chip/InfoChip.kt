package com.example.lab2_g10_mad.ui.components.chip

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.ThirdTextColor

@Composable
fun InfoChip(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit = {
        Text(
            fontFamily = JakartaPlusSans,
            fontWeight = FontWeight.Normal,
            fontSize = 24.sp,
            color = FourthTextcolor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            text = "Placeholder"
        )
        Text(
            fontFamily = JakartaPlusSans,
            fontWeight = FontWeight.Normal,
            fontSize = 18.sp,
            color = ThirdTextColor,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            text = "placeholder"
        )
    },
) {
    Column(
        modifier = modifier
            .clip(
                RoundedCornerShape(28.dp)
            )
            .background(Color.White)
            .padding(
                vertical = 8.dp,
                horizontal = 30.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(3.dp)
    ) {
       content()
    }
}

@Preview(showBackground = false, widthDp = 200)
@Composable
fun InfoChipPreview() {
    InfoChip()
}