package com.example.lab2_g10_mad.domain.usecase

import android.util.Log
import com.example.lab2_g10_mad.data.auth.AuthRepository
import com.example.lab2_g10_mad.data.mapper.toDomain
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.domain.util.OperationResult
import com.example.lab2_g10_mad.ui.model.RecipeShoppingUI
import javax.inject.Inject

class ClearShoppingListCheckedIngredientsUseCase @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(recipeList: List<RecipeShoppingUI>): OperationResult<Boolean> {
        val currentUserId = authRepository.currentUserId
            ?: return OperationResult.Error("User not logged in")

        // 1. Remove checked ingredients from shopping list
        // 2. Remove empty recipes from shopping list
        val updatedDomainList = recipeList.map { recipe ->
            val remainingIngredients = recipe.ingredients.filter { ingredient ->
                recipe.checkedIngredients[ingredient.id] != true
            }
            recipe.copy(ingredients = remainingIngredients)
        }.filter { it.ingredients.isNotEmpty() } // Filtro ricette vuote
            .map { it.toDomain() } // Conversione a domain model per la repository

        Log.d("ClearShoppingList", "Updated recipe shopping list ${updatedDomainList.size}")

        // 3. Update shopping list in repository
        return profileRepository.updateShoppingListSelectedIngredients(currentUserId, updatedDomainList)
    }
}