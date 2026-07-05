package com.example.lab2_g10_mad.ui.components.recipe

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.model.ReviewUI
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor
import com.example.lab2_g10_mad.ui.components.chip.InfoChip
import com.example.lab2_g10_mad.ui.components.recipe.reviews.RecipeReview
import com.example.lab2_g10_mad.ui.components.recipe.reviews.WriteReviewButton
import com.example.lab2_g10_mad.ui.components.recipe.reviews.WriteReviewPanel
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.ThirdTextColor
import com.example.lab2_g10_mad.ui.viewmodel.ReviewEditorState

@Composable
fun CommunityReviewsItem(
    reviewUIS: List<ReviewUI>,
    reviewsNumber: Int = 89,
    reviewsScore: Float = 4.8F,
    reviewEditorState: ReviewEditorState,
    onWriteReviewClick: () -> Unit = {},
    onReviewSubmit: (score: Int, description: String, photoList: List<String>) -> Unit = { _, _, _ -> },
    onReviewPanelClose: () -> Unit = {},
    onAddPhotoClick: () -> Unit = {},
    onRemovePhoto: (Int) -> Unit = {},
    onCameraClick: () -> Unit = {},
    onGalleryClick: () -> Unit = {},
    onDismissPhotoPopUp: () -> Unit = {},
    isRecipeMine: Boolean = false,
    hasCompletedRecipe: Boolean = false,
) {
    val showWriteReviewPanel = reviewEditorState.showWriteReviewPanel

    Column(
        modifier = Modifier
            .padding(vertical = 16.dp)
    ) {
        // Community Reviews Title
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp)
        ) {
            Text(
                text = "Community Reviews",
                fontWeight = FontWeight.ExtraBold,
                color = PrimaryTextColor,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 28.sp
            )
        }

        // Score and Number of Reviews
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .padding(horizontal = 20.dp)
        ) {
            Column {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color(0xFFFFB300),
                )
            }
            Column(
                modifier = Modifier.padding(start = 4.dp)
            ) {
                Text(
                    text = "%.1f".format(reviewsScore),
                    color = PrimaryTextColor,
                    fontWeight = FontWeight.Bold
                )
            }
            Column(
                modifier = Modifier.padding(start = 24.dp)
            ) {
                Text(
                    text = "Based on $reviewsNumber reviews",
                    color = SecondaryTextColor,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Write Review Button or Panel depending on the state
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .clip(RoundedCornerShape(24.dp))
        ) {

            Column() {
                if (!isRecipeMine) {
                    if (showWriteReviewPanel) {
                        WriteReviewPanel(
                            onClose = {
                                onReviewPanelClose()
                            },
                            onSubmit = { score, description, photoList ->
                                onReviewSubmit(score, description, photoList)
                            },
                            photoList = reviewEditorState.editablePhotoList,
                            isPopUpPhotoOpen = reviewEditorState.isPopUpPhotoOpen,
                            onAddPhotoClick = onAddPhotoClick,
                            onRemovePhoto = onRemovePhoto,
                            onCameraClick = onCameraClick,
                            onGalleryClick = onGalleryClick,
                            onDismissPhotoPopUp = onDismissPhotoPopUp,
                            isLoading = reviewEditorState.isLoading,
                            errorMessage = reviewEditorState.errorMessage,
                        )
                    } else {
                        if (!hasCompletedRecipe) {
                            // Informative dialog that explain Write Review restrictions
                            InfoChip(
                                modifier = Modifier.padding(bottom = 16.dp),
                            ) {
                                Column (
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "Attention!",
                                        fontFamily = JakartaPlusSans,
                                        fontWeight = FontWeight.SemiBold,
                                        color = FourthTextcolor,
                                    )
                                    Text(
                                        text = "In order to write a review, you first need to complete the recipe and add it to your done list!",
                                        fontFamily = JakartaPlusSans,
                                        fontWeight = FontWeight.SemiBold,
                                        color = ThirdTextColor,
                                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                    )
                                }
                            }
                        }
                        WriteReviewButton(
                            onClick = {
                                onWriteReviewClick()
                            }
                        )
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (reviewUIS.isEmpty()) {
                Text(
                    text = "No reviews yet",
                    color = SecondaryTextColor,
                    fontWeight = FontWeight.Bold,
                )
            }
            //RecipeReview(reviews)
            reviewUIS.forEach { review ->
                RecipeReview(review)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CommunityReviewsItemPreview() {
    val reviews = listOf(
        ReviewUI(
            id = "1",
            authorName = "John ",
            authorTag = "Creator",
            authorImageUrl = "",
            description = "Very good recipe",
            score = 5,
            photoList = emptyList()
            ),
        ReviewUI(
            id = "2",
            authorName = "Carl ",
            authorTag = "Chef",
            authorImageUrl = "",
            description = "Not Very good recipe",
            score = 1,
            photoList = emptyList()
        ),
    )
    CommunityReviewsItem(
        reviewUIS = reviews,
        reviewsNumber = 89,
        reviewsScore = 4.8F,
        reviewEditorState = ReviewEditorState(showWriteReviewPanel = true),
        onWriteReviewClick = {},
        onReviewSubmit = { _, _, _ -> },
        onReviewPanelClose = {},
        onAddPhotoClick = {},
        onRemovePhoto = {},
        onCameraClick = {},
        onGalleryClick = {},
        onDismissPhotoPopUp = {},
        isRecipeMine = false,
        hasCompletedRecipe = true,
    )
}

@Preview(showBackground = true)
@Composable
fun CommunityReviewsItemPreview2() {
    CommunityReviewsItem(
        reviewUIS = emptyList(),
        reviewsNumber = 0,
        reviewsScore = 0F,
        reviewEditorState = ReviewEditorState(),
        onWriteReviewClick = {},
        onReviewSubmit = { _, _, _ -> },
        onReviewPanelClose = {},
        onAddPhotoClick = {},
        onRemovePhoto = {},
        onCameraClick = {},
        onGalleryClick = {},
        onDismissPhotoPopUp = {},
        isRecipeMine = false,
    )
}

@Preview(showBackground = true)
@Composable
fun CommunityReviewsItemPreview3() {
    CommunityReviewsItem(
        reviewUIS = emptyList(),
        reviewsNumber = 0,
        reviewsScore = 0F,
        reviewEditorState = ReviewEditorState(),
        onWriteReviewClick = {},
        onReviewSubmit = { _, _, _ -> },
        onReviewPanelClose = {},
        onAddPhotoClick = {},
        onRemovePhoto = {},
        onCameraClick = {},
        onGalleryClick = {},
        onDismissPhotoPopUp = {},
        isRecipeMine = true,
    )
}
