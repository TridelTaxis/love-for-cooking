package com.example.lab2_g10_mad.ui.screens.recipe


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.domain.model.CourseType
import com.example.lab2_g10_mad.domain.model.CostRange
import com.example.lab2_g10_mad.domain.model.Difficulty
import com.example.lab2_g10_mad.ui.components.buttons.PrimaryButton
import com.example.lab2_g10_mad.ui.components.createRecipe.*
import com.example.lab2_g10_mad.ui.components.editView.*
import com.example.lab2_g10_mad.ui.components.titles.Title
import com.example.lab2_g10_mad.ui.components.ImagePickerBottomSheet
import com.example.lab2_g10_mad.ui.model.CourseTypeUI
import com.example.lab2_g10_mad.ui.model.CuisineUI
import com.example.lab2_g10_mad.ui.model.DietaryNeedUI
import com.example.lab2_g10_mad.ui.model.IngredientUI
import com.example.lab2_g10_mad.ui.theme.*
import com.example.lab2_g10_mad.ui.viewmodel.EditorMode
import com.example.lab2_g10_mad.ui.viewmodel.RecipeEditorState


@Composable
fun RecipeEditorScreen(
    onBack: () -> Unit,
    onDone: () -> Unit,
    onAttemptSave: (onSuccess: () -> Unit) -> Unit,
    state: RecipeEditorState,
    selectedIngredients: List<IngredientUI>,
    selectedCuisines: List<CuisineUI>,
    selectedDietaryNeeds: List<DietaryNeedUI>,
    onUpdateImage: () -> Unit,
    onCameraClick: () -> Unit,
    onGalleryClick: () -> Unit,
    onTogglePopUpPhoto: () -> Unit,
    onUpdateTitle: (String) -> Unit,
    onUpdatePrepTime: (Int) -> Unit,
    onUpdateServings: (Int) -> Unit,
    onUpdateCost: (CostRange) -> Unit,
    onUpdateDifficulty: (Difficulty) -> Unit,
    onUpdateCourseType: (CourseType) -> Unit,
    onAddMoreIngredient: () -> Unit,
    onUpdateIngredientQuantity: (String, Int) -> Unit,
    onRemoveIngredient: (String) -> Unit,
    onAddMoreCuisine: () -> Unit,
    onRemoveCuisine: (String) -> Unit,
    onToggleDietaryNeed: (String) -> Unit,
    onUpdateChefSecret: (String) -> Unit,
    onUpdateStepDescription: (Int, String) -> Unit,
    onUpdateStepImage: (Int) -> Unit,
    onAddStep: () -> Unit,
    onDelete: () -> Unit = {},
) {
    val scrollState = rememberScrollState()
    var showDeleteConfirmation by remember { mutableStateOf(false) }

    if (showDeleteConfirmation) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirmation = false },
            title = {
                Text(
                    text = "Delete Recipe",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "Are you sure you want to delete this recipe? This action cannot be undone.",
                    color = Color.DarkGray
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirmation = false
                        onDelete()
                    }
                ) {
                    Text("Delete", color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDeleteConfirmation = false }
                ) {
                    Text("Cancel", color = Color.Gray)
                }
            },
            containerColor = Color(0xFFEEEEEE),
            tonalElevation = 8.dp
        )
    }

    Scaffold(
        containerColor = BackgroundPink,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = FourthTextcolor
                    )
                }
                Text(
                    text = "Love 4 cooking",
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    color = FourthTextcolor,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                if (state.mode == EditorMode.EDIT) {
                    IconButton(onClick = { showDeleteConfirmation = true }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete",
                            tint = Color(0xFFD32F2F)
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.width(48.dp))
                }
            }
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (state.titleError) { Text(text = "Title is required", color = MaterialTheme.colorScheme.error) }
                if (state.imageError) { Text(text = "Image is required", color = MaterialTheme.colorScheme.error) }
                if (state.prepTimeError) { Text(text = "Prep time is required", color = MaterialTheme.colorScheme.error) }
                if (state.ingredientError) { Text(text = "At least one ingredient is required", color = MaterialTheme.colorScheme.error) }
                if (state.stepError) { Text(text = "Step description is required", color = MaterialTheme.colorScheme.error) }
                if (state.remixError) { Text(text = "Please change the title for your remix", color = MaterialTheme.colorScheme.error) }

                PrimaryButton(
                    text = when (state.mode) {
                        EditorMode.CREATE -> "Publish Recipe"
                        EditorMode.EDIT -> "Save Recipe"
                        EditorMode.REMIX -> "Publish Remix"
                    },
                    onClick = {
                        onAttemptSave {
                            onDone()
                        }
                    },
                    isLoading = state.isLoading,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Header Titolo
            Title(
                text = when (state.mode) {
                    EditorMode.CREATE -> "Publish a new recipe"
                    EditorMode.EDIT -> "Edit your recipe"
                    EditorMode.REMIX -> "Personalize & Remix"
                },
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )

            // Sezione Immagine
            RecipeImagePicker(
                hasImage = state.editableImageUrl.isNotEmpty(),
                onAddPhoto = onUpdateImage,
                imageURL = state.editableImageUrl
            )

            if (state.isPopUpPhotoOpen) {
                ImagePickerBottomSheet(
                    onDismiss = onTogglePopUpPhoto,
                    onSelectCamera = onCameraClick,
                    onSelectGallery = onGalleryClick
                )
            }

            // Sezione Nome Ricetta
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                EditHeader("RECIPE NAME")
                EditProfileTextField(
                    value = state.editableTitle,
                    onValueChange = onUpdateTitle,
                    placeholder = "e.g. Saffron Infused Risotto"
                )
            }

            // Prep Time e Servings
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    EditHeader("MAX PREP TIME")
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(BackgroundPink)
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = FourthTextcolor, modifier = Modifier.size(20.dp))
                        BasicTextField(
                            value = if (state.editablePrepTime == 0) "" else state.editablePrepTime.toString(),
                            onValueChange = { onUpdatePrepTime(it.toIntOrNull() ?: 0) },
                            textStyle = TextStyle(color = PrimaryTextColor, fontSize = 16.sp, fontWeight = FontWeight.Bold),
                            modifier = Modifier.width(40.dp),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            decorationBox = { innerTextField ->
                                if (state.editablePrepTime == 0) Text("0", color = Color.Gray, fontSize = 16.sp)
                                innerTextField()
                            }
                        )
                        Text(text = "mins", color = SecondaryTextColor, fontSize = 14.sp)
                    }
                }

                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    EditHeader("SERVINGS")
                    ServingsCounter(
                        value = state.editableServings,
                        onIncrement = { onUpdateServings(state.editableServings + 1) },
                        onDecrement = { onUpdateServings(state.editableServings - 1) }
                    )
                }
            }

            // Cost Range
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                EditHeader("COST RANGE")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val costs = listOf(CostRange.LOW to "0-5€", CostRange.MEDIUM to "5-10€", CostRange.HIGH to ">10€")
                    costs.forEach { (range, label) ->
                        CuisineCheckItem(
                            label = label,
                            isSelected = state.editableCost == range,
                            onToggle = { onUpdateCost(range) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Difficulty
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                EditHeader("DIFFICULTY")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Difficulty.entries.forEach { diff ->
                        CuisineCheckItem(
                            label = diff.name.lowercase().replaceFirstChar { it.uppercase() },
                            isSelected = state.editableDifficulty == diff,
                            onToggle =  { onUpdateDifficulty(diff) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Course Type
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                EditHeader("COURSE TYPE")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    val courses = CourseType.entries
                    val chunkedCourses = courses.chunked(2)
                    chunkedCourses.forEach { rowCourses ->
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            rowCourses.forEach { course ->
                                CuisineCheckItem(
                                    label = CourseTypeUI.fromInt(course.value).label,
                                    isSelected = state.editableCourseType == course,
                                    onToggle = { onUpdateCourseType(course) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // Ingredients Section
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                EditHeader("INGREDIENTS")
                selectedIngredients.forEach { ingredient ->
                    SimpleIngredientRow(
                        ingredientUI = ingredient,
//                        onNameChange = {
//                            // how the name of the ingredients can change?
//                        },
                        onDelete = {
                            onRemoveIngredient(ingredient.id)
                        },
                        onQuantityChange = {
                            onUpdateIngredientQuantity(ingredient.id, it.toIntOrNull() ?: 0)
                        }
                    )
                }
                AddButton(label = "Add new ingredient", onClick = onAddMoreIngredient)
            }

            // Cuisines Types
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                EditHeader(title = "CUISINE TYPES")
                ChipGroup(
                    chips = selectedCuisines,
                    onMoreClick = onAddMoreCuisine,
                    onRemoveChip = { cuisine -> onRemoveCuisine(cuisine.id) },
                    buttonLabel = "Add more cuisine type"
                )
            }

            // Dietary Restrictions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                EditHeader(
                    title = "DIETARY NEEDS",
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "Select multiple",
                    fontSize = 12.sp,
                    color = PrimaryTextColor.copy(alpha = 0.5f)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                selectedDietaryNeeds.forEach { dietaryNeed ->
                    DietaryNeedItem(
                        label = dietaryNeed.name,
                        icon = dietaryNeed.icon,
                        isChecked = state.committedDietaryNeedIds.contains(dietaryNeed.id),
                        onCheckedChange = {
                            onToggleDietaryNeed(dietaryNeed.id)
                        }
                    )
                }
            }

            // Chef Secret
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                EditHeader("CHEF SECRET")
                EditProfileTextField(
                    value = state.editableChefSecret,
                    onValueChange = onUpdateChefSecret,
                    placeholder = "Tell a secret to master this recipe..."
                )
            }

            // Preparation Steps
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                EditHeader("PREPARATION STEPS")
                state.editableSteps.forEachIndexed { index, step ->
                    RecipeStepCard(
                        stepNumber = index + 1,
                        description = step.description,
                        hasImage = step.imageURL.isNotEmpty(),
                        onDescriptionChange =  { onUpdateStepDescription(index, it) },
                        onAddPhoto = {
                            onUpdateStepImage(index)
                        },
                        imageURL = step.imageURL
                    )
                }
                AddButton(label = "Add Another Step", onClick = onAddStep)
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}


@Preview (showBackground = true, heightDp = 2000)
@Composable
fun RecipeEditorScreenPreview() {
    RecipeEditorScreen(
        onBack = {},
        onDone = {},
        onAttemptSave = {},
        state = RecipeEditorState(
            mode = EditorMode.CREATE,
            sourceDomainId = "",
            cameraTarget = null,
            isPopUpPhotoOpen = false,
            saveError = false,
            titleError = false,
            imageError = false, 
            prepTimeError = false, 
            ingredientError = false, 
            stepError = false, 
            remixError = false, 
            editableTitle = "", 
            editableImageUrl = "", 
            editablePrepTime = 0, 
            editableServings = 1, 
            editableDifficulty = Difficulty.EASY, 
            editableCost = CostRange.LOW, 
            editableChefSecret = "", 
            editableSteps = listOf(),
            committedIngredientIds = emptySet(), 
            draftIngredientIds = emptySet(), 
            ingredientQuantities = emptyMap(), 
            committedCuisineIds = emptySet(), 
            draftCuisineIds = emptySet(), 
            committedDietaryNeedIds = emptySet(), 
            ingredientCuisineQuery = "", 
            prevOwnerId = "", 
        ),
        selectedIngredients = listOf(
            IngredientUI(
                id = "",
                name = "Tomato Sauce",
                imageURL = "",
                description = "",
                isSelected = false,
                quantity = 1,
                unitMeasure = "ml"
            ),
            IngredientUI(
                id = "",
                name = "Salt",
                imageURL = "",
                description = "",
                isSelected = false,
                quantity = 10,
                unitMeasure = "g"
            ),
            IngredientUI(
                id = "",
                name = "Flour",
                imageURL = "",
                description = "",
                isSelected = false,
                quantity = 750,
                unitMeasure = "g"
            ),
        ),
        selectedCuisines = emptyList(),
        selectedDietaryNeeds = emptyList(),
        onUpdateImage = {},
        onCameraClick = {},
        onGalleryClick = {},
        onTogglePopUpPhoto = {},
        onUpdateTitle = {},
        onUpdatePrepTime = {},
        onUpdateServings = {},
        onUpdateCost = {},
        onUpdateDifficulty = {},
        onUpdateCourseType = {},
        onAddMoreIngredient = {},
        onUpdateIngredientQuantity = { _, _ -> },
        onRemoveIngredient = {},
        onAddMoreCuisine = {},
        onRemoveCuisine = {},
        onToggleDietaryNeed = {},
        onUpdateChefSecret = {},
        onUpdateStepDescription = { _, _ -> },
        onUpdateStepImage = {},
        onAddStep = {}
    ) {
    }
        

}