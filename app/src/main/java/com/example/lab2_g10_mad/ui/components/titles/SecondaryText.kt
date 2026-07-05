package com.example.lab2_g10_mad.ui.components.titles

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans

@Composable
fun SecondaryText(
    text: String = "placeholder",
    fontSize: TextUnit = 15.sp
) {
    Text(
        color = FourthTextcolor,
        text = text,
        fontFamily = JakartaPlusSans,
        fontWeight = FontWeight.Bold,
        fontSize = fontSize
    )
}

@Composable
@Preview(showBackground = false)
fun SecondaryTextPreview(){
    SecondaryText()
}