package com.example.lab2_g10_mad.domain.usecase

import com.example.lab2_g10_mad.data.mapper.toRecipeCard
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.ui.model.RecipeCard
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetMostSavedRecipesUseCase @Inject constructor(
    private val recipeRepository: RecipeRepository
) {
    operator fun invoke(): Flow<List<RecipeCard>> {
        val savedRecipes = recipeRepository.getAllRecipes()
            .map { recipes ->
                recipes.sortedByDescending { recipe ->
                    recipe.savedCount
                }.map {
                    it.toRecipeCard()
                }
            }
        return savedRecipes
    }
}