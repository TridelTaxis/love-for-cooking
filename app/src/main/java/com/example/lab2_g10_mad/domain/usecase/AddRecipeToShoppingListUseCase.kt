package com.example.lab2_g10_mad.domain.usecase

import com.example.lab2_g10_mad.data.auth.AuthRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class AddRecipeToShoppingListUseCase @Inject constructor(
    private val recipeRepository: RecipeRepository,
    private val profileRepository: ProfileRepository,
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(recipeId: String): OperationResult<Boolean> {
        return try {
            val currentUserId = authRepository.currentUserId
                ?: return OperationResult.Error("User not logged in")

            // Fetch the full recipe details
            val recipe = recipeRepository.getRecipeById(recipeId).first()
                ?: return OperationResult.Error("Recipe not found")

            // Add recipe to shopping list
            profileRepository.addRecipeToShoppingList(currentUserId, recipe)
        } catch (e: Exception) {
            OperationResult.Error(e.message ?: "Unknown error")
        }
    }
}
