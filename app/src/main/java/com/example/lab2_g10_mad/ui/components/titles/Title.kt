package com.example.lab2_g10_mad.ui.components.titles

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor

@Composable
fun Title(
    text: String = "placeholder",
    size: TextUnit = 30.sp,
    textAlign: TextAlign = TextAlign.Center,
    modifier: Modifier = Modifier
) {
    Text(
        modifier = Modifier,
        color = PrimaryTextColor,
        text = text,
        fontFamily = JakartaPlusSans,
        fontWeight = FontWeight.Bold,
        fontSize = size,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        textAlign = textAlign
    )
}

@Preview(showBackground = false)
@Composable
fun TitlePreview() {
    Title()
}