package com.example.lab2_g10_mad.data.mapper

import com.example.lab2_g10_mad.domain.model.UpdateProfileRequest
import com.example.lab2_g10_mad.ui.viewmodel.EditProfileState

fun EditProfileState.toDomainRequest(postedRecipeIds: List<String>): UpdateProfileRequest {
    val nameParts = this.editableFullName.split(" ", limit = 2)
    return UpdateProfileRequest(
        id = "",
        firstName = nameParts.getOrElse(0) { "" },
        lastName = nameParts.getOrElse(1) { "" },
        tag = this.editableTag,
        description = this.editableDescription,
        imageURL = this.editableProfileImageURL,
        cookingRole = this.committedCookingRole.toDomain(),
        preferredCuisineIds = this.committedCuisineIds.toList(),
        preferredIngredientIds = this.committedIngredientIds.toList(),
        preferredDietaryNeedIds = this.committedDietaryNeedIds.toList(),
        postedRecipeIds = postedRecipeIds
    )
}