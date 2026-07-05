package com.example.lab2_g10_mad.domain.usecase

import android.util.Log
import com.example.lab2_g10_mad.data.auth.SessionManager
import com.example.lab2_g10_mad.data.mapper.toRecipeCard
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.ui.model.RecipeCard
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetRecommendedForYouRecipesUseCase @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val recipeRepository: RecipeRepository
) {
    operator fun invoke(): Flow<List<RecipeCard>> {
        val userId = SessionManager.currentUserId
        return flow {
            val favouriteIngredients = profileRepository.getFavouritesIngredients(userId) ?: emptyList()
            Log.d("GetRecommendedForYouRecipesUseCase", "Favorutie ingredients of the profile: $favouriteIngredients")

            emitAll(
                recipeRepository.getAllRecipes().map { recipes ->
                    Log.d("GetRecommendedForYouRecipesUseCase", "Recipes: $recipes")
                    recipes
                        .filter { recipe ->
                            recipe.ingredientList
                                .count { it.ingredient.id in favouriteIngredients } >= 2
                        }
                        .map { recipe -> recipe.toRecipeCard() }
                }
            )
        }
    }
}