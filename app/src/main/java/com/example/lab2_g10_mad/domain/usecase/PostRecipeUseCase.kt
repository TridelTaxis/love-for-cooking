package com.example.lab2_g10_mad.domain.usecase

import android.util.Log
import com.example.lab2_g10_mad.data.auth.SessionManager
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.domain.util.OperationResult
import javax.inject.Inject
class PostRecipeUseCase @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val recipeRepository: RecipeRepository
) {
    suspend operator fun invoke(recipe: Recipe): OperationResult<Boolean> {
        return try {
            val currentUserId = SessionManager.currentUserId
            val recipeToSave = if (recipe.id.isEmpty()) {
                val newId = recipeRepository.getNewRecipeId()
                recipe.copy(id = newId)
            } else {
                recipe
            }
            when (val result = recipeRepository.updateRecipe(recipeToSave)) {
                is OperationResult.Success -> {
                    val updatedRecipe = result.data
                    if (updatedRecipe != null) {
                        Log.d("PostRecipeUseCase", "Recipe updated successfully: $updatedRecipe")
                        OperationResult.Success(updatedRecipe.id)
                    } else {
                        Log.e("PostRecipeUseCase", "Updated recipe is null")
                        OperationResult.Error("Error updating recipe: updated recipe is null")
                    }
                }

                is OperationResult.Error -> {
                    Log.e("PostRecipeUseCase", "Error updating recipe: ${result.message}")
                    OperationResult.Error(result.message)
                }
            }
            return when (val result = profileRepository.addPostedRecipeId(currentUserId, recipe.id)) {
                is OperationResult.Success -> {
                    Log.d("PostRecipeUseCase", "Recipe added to posted recipes successfully")
                    OperationResult.Success(true)
                }
                is OperationResult.Error -> {
                    Log.e("PostRecipeUseCase", "Error adding recipe to posted recipes: ${result.message}")
                    OperationResult.Error(result.message)
                }
            }
        } catch (e: Exception) {
            Log.e("PostRecipeUseCase", "Error updating recipe", e)
            OperationResult.Error(e.message ?: "Unknown error")
        }
    }
}