package com.example.lab2_g10_mad.ui.components.recipe.reviews

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.components.ImagePickerBottomSheet
import com.example.lab2_g10_mad.ui.components.buttons.PrimaryButton
import com.example.lab2_g10_mad.ui.theme.*
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor

@Composable
fun WriteReviewPanel(
    onClose: () -> Unit,
    onSubmit: (score: Int, description: String, photoList: List<String>) -> Unit,
    photoList: List<String> = emptyList(),
    isPopUpPhotoOpen: Boolean = false,
    onAddPhotoClick: () -> Unit = {},
    onRemovePhoto: (Int) -> Unit = {},
    onCameraClick: () -> Unit = {},
    onGalleryClick: () -> Unit = {},
    onDismissPhotoPopUp: () -> Unit = {},
    isLoading: Boolean = false,
    errorMessage: String? = null,
) {
    var reviewScore by remember { mutableStateOf(-1) }
    var reviewDescription by remember { mutableStateOf("") }
    var scoreError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .background(Color(0xFFFFDAD8))
            .padding(horizontal = 24.dp)
            .padding(vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Write a review",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 28.sp,
                color = PrimaryTextColor,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            IconButton(onClick = { if (!isLoading) onClose() }) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Back",
                    tint = FourthTextcolor
                )
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            RatingInput(
                rating = reviewScore,
                onRatingChange = {
                    if (!isLoading) {
                        reviewScore = it
                        scoreError = false
                    }
                }
            )

            ReviewTextField(
                value = reviewDescription,
                onValueChange = { if (!isLoading) reviewDescription = it },
                label = "DESCRIPTION",
                placeholder = "e.g. Very nice recipe !"
            )

            ReviewPhotosSection(
                photoList = photoList,
                onAddPhotoClick = { if (!isLoading) onAddPhotoClick() },
                onRemovePhoto = { index -> if (!isLoading) onRemovePhoto(index) }
            )
        }

        if (scoreError) {
            Text(
                text = "Please select a rating",
                color = Color.Red,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = Color.Red,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        PrimaryButton(
            text = "Publish Review",
            onClick = {
                if (reviewScore < 0) {
                    scoreError = true
                } else {
                    onSubmit(reviewScore, reviewDescription, photoList)
                }
            },
            isLoading = isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp),
        )
    }

    // ImagePickerBottomSheet driven by ViewModel state
    if (isPopUpPhotoOpen && !isLoading) {
        ImagePickerBottomSheet(
            onDismiss = onDismissPhotoPopUp,
            onSelectCamera = onCameraClick,
            onSelectGallery = onGalleryClick,
            title = "Add a photo to your review!"
        )
    }
}

@Preview
@Composable
fun WriteReviewPanelPreview() {
    // Preview without ViewModel - for design reference only
    // In production, pass RecipeViewModel instance
}
