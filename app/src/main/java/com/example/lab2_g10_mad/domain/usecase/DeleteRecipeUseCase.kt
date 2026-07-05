package com.example.lab2_g10_mad.domain.usecase

import android.util.Log
import com.example.lab2_g10_mad.data.auth.SessionManager
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.domain.util.OperationResult
import javax.inject.Inject

class DeleteRecipeUseCase @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val recipeRepository: RecipeRepository
) {
    suspend operator fun invoke(recipeId: String): OperationResult<Boolean> {
        return try {
            val currentUserId = SessionManager.currentUserId
            
            // Delete the recipe document
            when (val deleteResult = recipeRepository.deleteRecipeById(recipeId)) {
                is OperationResult.Success -> {
                    Log.d("DeleteRecipeUseCase", "Recipe $recipeId deleted from Firestore")
                }
                is OperationResult.Error -> {
                    Log.e("DeleteRecipeUseCase", "Error deleting recipe: ${deleteResult.message}")
                    return deleteResult
                }
            }

            // Remove from user's posted recipes and decrement count
            val result = profileRepository.removePostedRecipeId(currentUserId, recipeId)
            return if (result is OperationResult.Success) {
                Log.d("DeleteRecipeUseCase", "Recipe removed from profile successfully")
                OperationResult.Success(true)
            } else {
                val errorMsg = (result as? OperationResult.Error)?.message ?: "Unknown error"
                Log.e("DeleteRecipeUseCase", "Error removing recipe from profile: $errorMsg")
                OperationResult.Error(errorMsg)
            }
        } catch (e: Exception) {
            Log.e("DeleteRecipeUseCase", "Error deleting recipe", e)
            OperationResult.Error(e.message ?: "Unknown error")
        }
    }
}
