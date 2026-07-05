package com.example.lab2_g10_mad.ui.components.titles


import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor

@Composable
fun SubTitle(text: String = "placeholder") {
    Text(
        color = SecondaryTextColor,
        text = text,
        fontFamily = JakartaPlusSans,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp
    )
}

@Preview(showBackground = false)
@Composable
fun SubTitlePreview() {
    SubTitle()
}