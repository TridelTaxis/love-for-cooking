package com.example.lab2_g10_mad.domain.usecase

import android.util.Log
import com.example.lab2_g10_mad.data.auth.SessionManager
import com.example.lab2_g10_mad.data.mapper.toEntity
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.domain.model.RecipeOwner
import com.example.lab2_g10_mad.domain.model.UpdateProfileRequest
import com.example.lab2_g10_mad.domain.util.OperationResult

import javax.inject.Inject

class UpdateProfileUseCase @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val recipeRepository: RecipeRepository
) {
    suspend operator fun invoke(editProfileRequest: UpdateProfileRequest): Boolean {
        val currentProfileId = SessionManager.currentUserId


        val fetchedProfile = profileRepository.getProfileById(currentProfileId)
            ?: return false

        val isIdentityChanged = fetchedProfile.name != editProfileRequest.firstName ||
                fetchedProfile.surname != editProfileRequest.lastName ||
                fetchedProfile.imageURL != editProfileRequest.imageURL

        val hasPostedRecipe = editProfileRequest.postedRecipeIds.isNotEmpty()

        val updatedProfile = fetchedProfile.copy(
            id = currentProfileId,
            name = editProfileRequest.firstName,
            surname = editProfileRequest.lastName,
            tag = editProfileRequest.tag,
            description = editProfileRequest.description,
            imageURL = editProfileRequest.imageURL,
            cookingRole = editProfileRequest.cookingRole,
            preferredCuisineIds = editProfileRequest.preferredCuisineIds,
            preferredIngredientIds = editProfileRequest.preferredIngredientIds,
            preferredDietaryNeedIds = editProfileRequest.preferredDietaryNeedIds,
            isValid = true
        )
        val updatedProfileEntity = updatedProfile.toEntity()

        var profileUpdateSuccess = false

        when (val result = profileRepository.updateProfile(updatedProfileEntity)) {
            is OperationResult.Success -> {
                Log.d("UploadProfileUseCase", "Profile updated")
                profileUpdateSuccess = true
            }
            is OperationResult.Error -> {
                Log.e("UploadProfileUseCase", result.message)
                return false
            }
        }

        if (profileUpdateSuccess && isIdentityChanged && hasPostedRecipe) {
            Log.d("UploadProfileUseCase", "Identity changed, updating creator info in recipes...")

            val newCreatorInfo = RecipeOwner(
                id = currentProfileId,
                name = editProfileRequest.firstName,
                surname = editProfileRequest.lastName,
                imageURL = editProfileRequest.imageURL
            )

            val postedRecipeIds = editProfileRequest.postedRecipeIds

            postedRecipeIds.forEach { id ->
                val recipe = recipeRepository.getRecipeByIdSnapshot(id)
                val newRecipeUpdated = recipe.copy(
                    recipeOwner = newCreatorInfo
                )
                recipeRepository.updateRecipe(newRecipeUpdated)
            }
        }

        return profileUpdateSuccess
    }
}