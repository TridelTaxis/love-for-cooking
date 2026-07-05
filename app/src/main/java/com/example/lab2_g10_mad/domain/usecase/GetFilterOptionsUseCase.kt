package com.example.lab2_g10_mad.domain.usecase


import com.example.lab2_g10_mad.data.mapper.toUIModel
import com.example.lab2_g10_mad.data.repository.CuisineRepository
import com.example.lab2_g10_mad.data.repository.DietaryNeedRepository
import com.example.lab2_g10_mad.data.repository.IngredientRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.data.util.Books
import com.example.lab2_g10_mad.ui.model.FilterOptionsUI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetFilterOptionsUseCase @Inject constructor(
    private val cuisineRepository: CuisineRepository,
    private val ingredientRepository: IngredientRepository,
    private val dietaryNeedRepository: DietaryNeedRepository,
) {
    operator fun invoke(): Flow<FilterOptionsUI> {
        val cuisinesFlow = cuisineRepository.getAllCuisines()
            .map { list -> list.map { it.toUIModel() } }

        val ingredientsFlow = ingredientRepository.getAllIngredients()
            .map { list -> list.map { it.toUIModel() } }

        val dietsFlow = dietaryNeedRepository.getAllDietaryNeeds()
            .map { list -> list.map { it.toUIModel() } }

        return combine(cuisinesFlow, ingredientsFlow, dietsFlow) { cuisines, ingredients, diets ->
            FilterOptionsUI(
                availableCuisines = cuisines,
                availableIngredients = ingredients,
                availableDiets = diets,
            )
        }
    }
}