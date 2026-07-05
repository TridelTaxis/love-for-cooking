package com.example.lab2_g10_mad.data.db.mock

import com.example.lab2_g10_mad.data.repository.CookingRoleRepository
import com.example.lab2_g10_mad.data.repository.CuisineRepository
import com.example.lab2_g10_mad.data.repository.DietaryNeedRepository
import com.example.lab2_g10_mad.data.repository.IngredientRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import javax.inject.Inject


class MockUpDatabase @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val cuisineRepository: CuisineRepository,
    private val ingredientRepository: IngredientRepository,
    private val recipeRepository: RecipeRepository,
    private val dietaryNeedRepository: DietaryNeedRepository,
    private val cookingRoleRepository: CookingRoleRepository
) {
    suspend fun seedDatabase() {
        cuisineRepository.clearAll()
        profileRepository.clearAll()
        ingredientRepository.clearAll()
        recipeRepository.clearAll()
        dietaryNeedRepository.clearAll()
        cookingRoleRepository.clearAll()

        seedProfileUseCaseData()
    }

    private suspend fun seedProfileUseCaseData(){
        profileRepository.mockupData(ProfileUseCaseData.mockProfile)
        cuisineRepository.mockupData(ProfileUseCaseData.mockCuisines)
        ingredientRepository.mockupData(ProfileUseCaseData.mockIngredients)
        recipeRepository.mockupData(ProfileUseCaseData.mockRecipes)
        dietaryNeedRepository.mockupData(ProfileUseCaseData.mockDietaryNeeds)
        cookingRoleRepository.mockupData(ProfileUseCaseData.mockCookingRole)
    }
}