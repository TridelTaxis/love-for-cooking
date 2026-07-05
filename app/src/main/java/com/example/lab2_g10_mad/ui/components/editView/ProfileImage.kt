package com.example.lab2_g10_mad.ui.components.editView

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.R
import kotlin.String

@Composable
fun ProfileImage(
    onImageClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    imageURL: String = "",
    size: Dp = 150.dp,
    isEditing: Boolean = false,
) {
    Box(
        modifier = modifier.size(120.dp),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            placeholder = painterResource(R.drawable.ic_defaul_avatar),
            error = painterResource(R.drawable.ic_defaul_avatar),
            model = imageURL,
            contentDescription = "Profile image placeholder",
            modifier = Modifier
                .size(size)
                .border(
                    BorderStroke(
                        7.dp,
                        Color.White
                    ),
                    shape = CircleShape
                )
                .padding(4.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        if(isEditing){
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(4.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.25f)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.camera_icon),
                    contentDescription = "Change profile picture",
                    colorFilter = ColorFilter.tint(Color.White),
                    modifier = Modifier
                        .size(36.dp)
                        .clickable {onImageClick() }
                )
            }
        }
        
    }
}

@Preview(showBackground = true)
@Composable
fun EditProfileImagePreview() {
    ProfileImage()
}