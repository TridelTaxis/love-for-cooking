package com.example.lab2_g10_mad.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton

import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import com.example.lab2_g10_mad.ui.components.ImagePickerBottomSheet
import com.example.lab2_g10_mad.ui.components.buttons.PrimaryButton
import com.example.lab2_g10_mad.ui.components.editView.ChipGroup
import com.example.lab2_g10_mad.ui.components.editView.CookingRoleCard
import com.example.lab2_g10_mad.ui.components.editView.DietaryNeedItem
import com.example.lab2_g10_mad.ui.components.editView.EditHeader
import com.example.lab2_g10_mad.ui.components.editView.EditProfileTextField
import com.example.lab2_g10_mad.ui.components.editView.ProfileImage
import com.example.lab2_g10_mad.ui.`interface`.SelectableItem
import com.example.lab2_g10_mad.ui.model.CookingRoleUI
import com.example.lab2_g10_mad.ui.model.CuisineUI
import com.example.lab2_g10_mad.ui.model.DietaryNeedUI
import com.example.lab2_g10_mad.ui.model.IngredientUI
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor

import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor
import com.example.lab2_g10_mad.ui.viewmodel.EditProfileState


@Composable
fun EditProfilePage(
    selectedIngredients: List<IngredientUI>,
    selectedCuisine: List<CuisineUI>,
    selectedDietaryNeeds: List<DietaryNeedUI>,
    cookingRoles: List<CookingRoleUI>,
    uiState: EditProfileState,
    onCuisineMoreClick: () -> Unit = {},
    onIngredientMoreClick: () -> Unit = {},
    onChangeFullName: (String) -> Unit = {},
    onChangeTag: (String) -> Unit = {},
    onChangeDescription: (String) -> Unit = {},
    onRemoveCuisineChip: (SelectableItem) -> Unit = {},
    onRemoveIngredientChip: (SelectableItem) -> Unit = {},
    onToggleDietaryNeed: (String) -> Unit = {},
    onToggleCookingRole: (CookingRoleUI) -> Unit = {},
    onBack: () -> Unit = {},
    onSave: () -> Unit = {},
    onCameraClick: () -> Unit = {},
    onGalleryClick: () -> Unit = {},
    onTogglePopUpPhoto: () -> Unit = {}
) {
    Scaffold(
        containerColor = BackgroundPink,
        bottomBar = {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                PrimaryButton(
                    isActive = uiState.canUserSave,
                    text = "Save",
                    onClick = onSave,
                    modifier = Modifier.fillMaxWidth(),
                    isLoading = uiState.isLoading
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if(uiState.isProfileValid){
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = FourthTextcolor
                        )
                    }
                    Text(
                        text = "Edit your profile",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryTextColor
                    )
                }
            }

            EditHeader(title = "PROFILE PICTURE")
            ProfileImage(isEditing = true, onImageClick = onTogglePopUpPhoto, imageURL = uiState.editableProfileImageURL)
            if(uiState.isPopUpPhotoOpen) {
                ImagePickerBottomSheet(
                    onDismiss = onTogglePopUpPhoto,
                    onSelectCamera = onCameraClick,
                    onSelectGallery = onGalleryClick
                )
            }

            EditHeader(title = "FULL NAME")
            EditProfileTextField(
                value = uiState.editableFullName,
                onValueChange = onChangeFullName,
                placeholder = "Your full name",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    capitalization = KeyboardCapitalization.Words
                )
            )

            EditHeader(title = "USERNAME")
            EditProfileTextField(
                value = uiState.editableTag,
                onValueChange = onChangeTag,
                placeholder = "@username",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Ascii,
                    capitalization = KeyboardCapitalization.None
                )
            )

            EditHeader(title = "DESCRIPTION")
            EditProfileTextField(
                value = uiState.editableDescription,
                onValueChange = onChangeDescription,
                placeholder = "Tell us about yourself...",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    capitalization = KeyboardCapitalization.Sentences
                )
            )

            EditHeader(title = "CUISINE TYPES")
            ChipGroup(
                chips = selectedCuisine,
                onMoreClick = onCuisineMoreClick,
                onRemoveChip =  onRemoveCuisineChip,
                buttonLabel = "Add more cuisine type"

            )

            EditHeader(title = "FAVORITE INGREDIENTS")
            ChipGroup(
                chips = selectedIngredients,
                onRemoveChip = onRemoveIngredientChip,
                onMoreClick = onIngredientMoreClick,
                buttonLabel = "Add more ingredient"
            )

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
                        isChecked = uiState.committedDietaryNeedIds.contains(dietaryNeed.id),
                        onCheckedChange = { isChecked ->
                            onToggleDietaryNeed(dietaryNeed.id)
                        }
                    )
                }
            }

            EditHeader(title = "COOKING ROLE")
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                cookingRoles.forEach { cookingRole ->
                    CookingRoleCard(
                        icon = cookingRole.icon,
                        title = cookingRole.name,
                        description = cookingRole.description,
                        isSelected = uiState.committedCookingRole.id == cookingRole.id,
                        onSelect = {
                            onToggleCookingRole(cookingRole)
                        }
                    )
                }

            }
        }
    }
}

