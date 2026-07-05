package com.example.lab2_g10_mad.domain.usecase

import android.util.Log
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.domain.model.Recipe
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class GetRecipeUseCase @Inject constructor(
    private val recipeRepository: RecipeRepository
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(recipeId: String): Flow<Recipe?> {
        return recipeRepository.getRecipeById(recipeId).flatMapLatest{ recipe ->
            if (recipe == null) {
                return@flatMapLatest flowOf(null)
            }
            return@flatMapLatest flowOf(recipe)
        }

    }

}