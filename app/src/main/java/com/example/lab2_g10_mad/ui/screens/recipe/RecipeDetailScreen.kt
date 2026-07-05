package com.example.lab2_g10_mad.ui.screens.recipe

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.model.RecipeUI
import com.example.lab2_g10_mad.ui.components.buttons.PersonalizeAndRemixButton
import com.example.lab2_g10_mad.ui.components.buttons.SaveRecipeButton
import com.example.lab2_g10_mad.ui.components.buttons.TryNowButton
import com.example.lab2_g10_mad.ui.components.card.ChefsSecretCard
import com.example.lab2_g10_mad.ui.components.card.RecipeProposalImage
import com.example.lab2_g10_mad.ui.components.recipe.IngredientSection
import com.example.lab2_g10_mad.ui.components.recipe.RecipeInstructionSection
import com.example.lab2_g10_mad.ui.components.recipe.RecipeProposalIntro
import com.example.lab2_g10_mad.ui.components.recipe.RecipeStats
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import androidx.compose.foundation.clickable
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab2_g10_mad.ui.components.recipe.CommunityReviewsItem
import com.example.lab2_g10_mad.ui.model.IngredientUI
import com.example.lab2_g10_mad.ui.model.RecipeStatsData
import com.example.lab2_g10_mad.ui.model.ReviewUI
import com.example.lab2_g10_mad.ui.viewmodel.ReviewEditorState

@Composable
fun RecipeDetailScreen(
    recipe: RecipeUI,
    recipeId: String,
    onBack: () -> Unit,
    onEditClick: () -> Unit,
    onRemixClick: () -> Unit,
    isMine: Boolean,
    onSaveClick: () -> Unit,
    isRecipeSaved: Boolean,
    isRecipeInShoppingList: Boolean = false,
    onAddToShoppingList: () -> Unit = {},
    onDoneClick: () -> Unit,
    onAuthorClick: () -> Unit,
    hasCompletedRecipe: Boolean = false,
    reviewEditorState: ReviewEditorState,
    onWriteReviewClick: () -> Unit,
    onReviewSubmit: ( score: Int, description: String, photoList: List<String>) -> Unit,
    onReviewPanelClose: () -> Unit,
    onAddPhotoClick: () -> Unit = {},
    onRemovePhoto: (Int) -> Unit = {},
    onCameraClick: () -> Unit = {},
    onGalleryClick: () -> Unit = {},
    onDismissPhotoPopUp: () -> Unit = {},
) {
    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .padding(horizontal = 20.dp, vertical = 20.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = FourthTextcolor
                    )
                }
                if (isMine) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .clickable { onEditClick() }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit recipe",
                            tint = FourthTextcolor
                        )
                        Text(
                            text = "Edit Recipe",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = FourthTextcolor,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                }
            }
        },
        containerColor = BackgroundPink
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            RecipeProposalImage(imageURL = recipe.imageURL)
            RecipeProposalIntro(
                recipeTitle = recipe.title,
                recipeAuthor = recipe.authorName,
                recipeRating = recipe.rating,
                recipeReviewsCount = recipe.reviewUIS.size,
                recipeCuisineList = recipe.cuisineList.map { it.name },
                courseType = recipe.courseType,
                dietaryNeeds = recipe.dietaryNeeds,
                onAuthorClick = onAuthorClick
            )
            PersonalizeAndRemixButton(
                onClick = onRemixClick
            )
            SaveRecipeButton(
                isSaved= isRecipeSaved,
                onClick = { onSaveClick()}
            )
            TryNowButton(
                onClick = { onDoneClick() },
                enabled = !hasCompletedRecipe
            )
            RecipeStats(recipe.stats)
            IngredientSection(
                ingredientUIWithQuantities = recipe.ingredientUIS,
                isRecipeInShoppingList = isRecipeInShoppingList,
                onAddToShoppingList = onAddToShoppingList
            )
            RecipeInstructionSection(recipe.instructions)
            if (!recipe.chefsSecret.isNullOrBlank()) {
                ChefsSecretCard(secret = recipe.chefsSecret)
            }
            CommunityReviewsItem(
                reviewUIS = recipe.reviewUIS,
                reviewsNumber = recipe.reviewUIS.size,
                reviewsScore = recipe.rating,
                reviewEditorState = reviewEditorState,
                onWriteReviewClick = { onWriteReviewClick() },
                onReviewSubmit = { score, description, photoList ->
                    onReviewSubmit(score, description, photoList)
                },
                onReviewPanelClose = onReviewPanelClose,
                onAddPhotoClick = onAddPhotoClick,
                onRemovePhoto = onRemovePhoto,
                onCameraClick = onCameraClick,
                onGalleryClick = onGalleryClick,
                onDismissPhotoPopUp = onDismissPhotoPopUp,
                isRecipeMine = isMine,
                hasCompletedRecipe = hasCompletedRecipe
            )

        }
    }
}



@Preview (showBackground = true, heightDp = 2000)
@Composable
fun RecipeDetailScreenPreview() {
    val recipe = RecipeUI(
        id = "1",
        title = "Recipe Title",
        ownerId = "1",
        authorName = "John Doe",
        authorImageUrl = "https://example.com/author_image.jpg",
        cuisineList = emptyList(),
        courseType = "Course Type",
        dietaryNeeds = listOf("Dietary Need"),
        imageRes = 200,
        stats = RecipeStatsData(
            prepTime = "30 minutes",
            servings = "4",
            cost = "Medium",
            difficulty = "Medium",
        ),
        ingredientUIS = listOf(
            IngredientUI(
                id = "",
                name = "Tomato Sauce",
                imageURL = "",
                description = "",
                isSelected = false,
                quantity = 10,
                unitMeasure = "ml"
            ),
            IngredientUI(
                id = "",
                name = "Salt",
                imageURL = "",
                description = "",
                isSelected = false,
                quantity = 5,
                unitMeasure = "g"
            ),
        ),
        instructions = listOf(),
        chefsSecret = "This is a chef's secret",
        imageURL = "https://example.com/image.jpg",
        rating = 4.5f,
        reviewCount = 20,
        reviewUIS = listOf(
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
        ),
    )

    RecipeDetailScreen(
        recipe = recipe,
        recipeId = recipe.id,
        onBack = {} ,
        onEditClick = {} ,
        onRemixClick = {} ,
        isMine = false ,
        onSaveClick = {} ,
        isRecipeSaved = false ,
        isRecipeInShoppingList = false ,
        onAddToShoppingList = {} ,
        onDoneClick = {} ,
        onAuthorClick = {} ,
        hasCompletedRecipe = true ,
        reviewEditorState = ReviewEditorState(showWriteReviewPanel = false) ,
        onWriteReviewClick = {},
        onReviewSubmit = {_, _, _ -> },
        onReviewPanelClose = {},
        onAddPhotoClick = {},
        onRemovePhoto = {},
        onCameraClick = {},
        onGalleryClick = {},
        onDismissPhotoPopUp = {}
    )
}