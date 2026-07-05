package com.example.lab2_g10_mad.ui.components.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.components.chip.InfoChip
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.ThirdTextColor

fun formatNumber(number: Int): String {
    return when {
        number > 1000 -> {
            val newValue = number / 1000.0
            "%.1fk".format(newValue).replace(",0", "")
        }
        else -> number.toString()
    }
}

@Composable
fun AdaptiveInfoChip(modifier: Modifier, number: Int, label: String) {
    InfoChip(modifier = modifier) {
        BoxWithConstraints(contentAlignment = Alignment.Center) {
            val numberFontSize = if (maxWidth < 100.dp) 20.sp else 24.sp
            val labelFontSize = if (maxWidth < 100.dp) 8.sp else 12.sp

            Column (
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = formatNumber(number),
                    fontFamily = JakartaPlusSans,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = numberFontSize,
                    color = FourthTextcolor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = label,
                    fontFamily = JakartaPlusSans,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = labelFontSize,
                    color = ThirdTextColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
@Composable
fun ProfileInfoChips(
    followerNumber: Int = 0,
    recipeNumber: Int = 0
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterHorizontally)
    ) {
        AdaptiveInfoChip(
            modifier = Modifier.weight(1f),
            number = followerNumber,
            label = "FOLLOWERS"
        )
        AdaptiveInfoChip(modifier = Modifier.weight(1f), number = recipeNumber, label = "RECIPES")
    }
}

@Composable
@Preview(showBackground = true)
fun ProfileInfoChipsPreview(){
    ProfileInfoChips()
}