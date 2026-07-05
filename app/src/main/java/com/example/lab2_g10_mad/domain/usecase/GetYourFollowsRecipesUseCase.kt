package com.example.lab2_g10_mad.domain.usecase

import android.util.Log
import com.example.lab2_g10_mad.data.auth.SessionManager
import com.example.lab2_g10_mad.data.mapper.toRecipeCard
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.ui.model.RecipeCard
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetYourFollowsRecipesUseCase @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val recipeRepository: RecipeRepository
){
    operator fun invoke(): Flow<List<RecipeCard>> = flow {
        val userId = SessionManager.currentUserId
        val followingList = profileRepository.getProfileById(userId)?.followingList ?: emptyList()
        Log.d("GetYourFollowsRecipesUseCase", "Following list: $followingList")
        val recipesList = mutableListOf<RecipeCard>()
        followingList.forEach { followingId ->
            val recipesIds = profileRepository.getProfileById(followingId)?.postedRecipeIds
            Log.d("GetYourFollowsRecipesUseCase", "Recipes list: $recipesIds")
            recipesIds?.forEach { recipeId ->
                val recipe = recipeRepository.getRecipeById(recipeId)
                recipe.first()?.toRecipeCard()?.let { recipesList.add(it) }
            }
        }
        Log.d("GetYourFollowsRecipesUseCase", "Recipes list: $recipesList")
        emit(recipesList)
    }

}