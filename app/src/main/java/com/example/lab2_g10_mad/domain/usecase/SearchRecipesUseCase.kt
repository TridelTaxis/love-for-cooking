package com.example.lab2_g10_mad.domain.usecase


import com.example.lab2_g10_mad.data.mapper.toRecipeCard
import com.example.lab2_g10_mad.data.repository.RecipeRepository

import com.example.lab2_g10_mad.ui.model.RecipeCard
import com.example.lab2_g10_mad.ui.model.SearchParamsUI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlin.collections.map

class SearchRecipesUseCase @Inject constructor(
    private val recipeRepository: RecipeRepository,
) {
    operator fun invoke(params: SearchParamsUI): Flow<List<RecipeCard>> {
        return recipeRepository.getRecipesByQuery(params).map { recipes ->
            recipes.map { recipe ->
                recipe.toRecipeCard()
            }
        }
    }
}
