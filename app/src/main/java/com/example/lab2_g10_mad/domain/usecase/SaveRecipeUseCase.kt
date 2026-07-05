package com.example.lab2_g10_mad.domain.usecase

import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class SaveRecipeUseCase @Inject constructor(
    private val recipeRepository: RecipeRepository ,
    private val profileRepository: ProfileRepository,
) {
    suspend operator fun invoke(profileId: String?, recipeId: String): OperationResult<Boolean> {
        return try {
            //check if a recipe exists with the given recipe id
            val recipe = recipeRepository.getRecipeById(recipeId).first()
                ?: return OperationResult.Error("Recipe not found")

            // add to profile if exists
            profileRepository.saveNewRecipeId(profileId, recipeId)

        } catch (e: Exception) {
            OperationResult.Error(e.message ?: "Unknown error")
        }
    }
}