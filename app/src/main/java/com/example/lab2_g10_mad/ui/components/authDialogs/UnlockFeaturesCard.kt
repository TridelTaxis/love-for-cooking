package com.example.lab2_g10_mad.ui.components.authDialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.ui.components.buttons.PrimaryButton
import com.example.lab2_g10_mad.ui.components.titles.Title
import com.example.lab2_g10_mad.ui.theme.BrownTextColor
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor
import com.example.lab2_g10_mad.ui.theme.ThirdTextColor

@Composable
fun UnlockFeaturesCard(onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(
            topStart = 30.dp,
            topEnd = 30.dp,
            bottomStart = 30.dp,
            bottomEnd = 30.dp
        ),
        modifier = Modifier
            .padding(
                horizontal = 20.dp,
                vertical = 20.dp
            )
    ) {
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .size(10.dp)
                .background(color = BrownTextColor)
        )
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .size(20.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 10.dp
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.fork_knife_icon),
                contentDescription = "Lock Icon",
                tint = SecondaryTextColor,
                modifier = Modifier
                    .size(80.dp)
                    .background(color = FourthTextcolor, shape = CircleShape)
                    .padding(20.dp)
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 20.dp
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Title(
                text = "Join the Kitchen",
                size = 40.sp,
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 10.dp
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            // Subtitle
            Text(
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                color = SecondaryTextColor,
                text = "Sign in to save your favorite recipes, leave reviews personalize your profile and much more!",
                fontFamily = JakartaPlusSans,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 20.dp
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            PrimaryButton(
                text = "Sign in to unlock all the features",
                onClick = onClick,
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 20.dp
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                fontFamily = JakartaPlusSans,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                color = ThirdTextColor,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
                letterSpacing = 1.sp,
                text = "-      LOVE   4   COOKING      -"
            )
        }
    }
}


@Preview
@Composable
fun UnlockFeaturesCardPreview() {
    UnlockFeaturesCard(
        onClick = {}
    )
}
