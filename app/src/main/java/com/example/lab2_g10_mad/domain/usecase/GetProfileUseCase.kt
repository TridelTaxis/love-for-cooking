package com.example.lab2_g10_mad.domain.usecase

import android.util.Log
import com.example.lab2_g10_mad.data.mapper.toUIModel
import com.example.lab2_g10_mad.data.repository.CuisineRepository
import com.example.lab2_g10_mad.data.repository.DietaryNeedRepository
import com.example.lab2_g10_mad.data.repository.IngredientRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.ui.model.ProfileUI
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GetProfileUseCase @Inject constructor(
    private val recipeRepository: RecipeRepository,
    private val profileRepository: ProfileRepository,
    private val cuisineRepository: CuisineRepository,
    private val ingredientRepository: IngredientRepository,
    private val dietaryNeedRepository: DietaryNeedRepository,
){

    /**
     * We avoided using reactive Flows for recipe lists to optimize performance.
     * Generating 'n' separate Flows for 'n' different recipes introduces unnecessary overhead,
     * making a one-shot fetch a much better fit for this use case.
     */
    suspend operator fun invoke(userId: String): ProfileUI? = withContext(Dispatchers.Default) {

        Log.d("GetUserProfileUseCase", "Requested profile: $userId")

        val profile = profileRepository.getProfileById(userId) ?: return@withContext null

        Log.d("GetUserProfileUseCase", "Requested profile: $profile")


        coroutineScope {
            Log.d("GetUserProfileUseCase", "Getting joins data...")
            val savedDeferred = async { recipeRepository.getRecipeByIds(profile.savedRecipeIds).reversed() }
            val postedDeferred = async { recipeRepository.getRecipeByIds(profile.postedRecipeIds).reversed() }
            val doneDeferred = async { recipeRepository.getRecipeByIds(profile.doneRecipeIds).reversed() }
            val cuisinesDeferred = async { cuisineRepository.getCuisineByIds(profile.preferredCuisineIds) }
            val ingredientsDeferred = async { ingredientRepository.getIngredientByIds(profile.preferredIngredientIds) }
            val dietaryNeedsDeferred = async { dietaryNeedRepository.getDietaryNeedByIds(profile.preferredDietaryNeedIds) }

            val saved = savedDeferred.await()
            val posted = postedDeferred.await()
            val done = doneDeferred.await()
            val cuisines = cuisinesDeferred.await()
            val ingredients = ingredientsDeferred.await()
            val dietaryNeeds = dietaryNeedsDeferred.await()

            Log.d("GetUserProfileUseCase", """
            ---- ProfileUI BUILD ----
            Saved: ${saved.map { it.id }}
            Posted: ${posted.map { it.id }}
            Done: ${done.map { it.id }}
            Cuisines: ${cuisines.map { it.id }}
            Ingredients: ${ingredients.map { it.id }}
            DietaryNeeds: ${dietaryNeeds.map { it.id }}
        """.trimIndent())

            profile.toUIModel(
                saved = saved,
                posted = posted,
                done = done,
                cuisines = cuisines,
                ingredients = ingredients,
                dietaryNeeds = dietaryNeeds
            )
        }
    }
}