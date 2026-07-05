package com.example.lab2_g10_mad.ui.components.titles


import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.ThirdTextColor

@Composable
fun PrimaryText(
    text: String = "Primary Text",
    size: TextUnit = 14.sp,
    textAlign: TextAlign = TextAlign.Center,
) {
    Text(
        modifier = Modifier.fillMaxWidth(),
        color = ThirdTextColor,
        text = text,
        fontFamily = JakartaPlusSans,
        fontWeight = FontWeight.Normal,
        fontSize = size,
        textAlign = textAlign
    )
}

@Preview(showBackground = false)
@Composable
fun PrimaryTextPreview() {
    PrimaryText("Kekkeroni")
}