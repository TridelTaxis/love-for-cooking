package com.example.lab2_g10_mad.ui.model

import com.example.lab2_g10_mad.domain.model.CookingRole
import com.example.lab2_g10_mad.domain.model.Cuisine
import com.example.lab2_g10_mad.domain.model.DietaryNeed
import com.example.lab2_g10_mad.domain.model.Ingredient

data class ProfileUI(
        val id: String = "",
        val profileImageURL: String = "",
        val followersNumber: Int = 0,
        val recipesNumber: Int = 0,
        val description: String = "",
        val fullName: String = "",
        val tag: String = "",
        val postedRecipes: List<RecipeCard> = emptyList(),
        val doneRecipes: List<RecipeCard> = emptyList(),
        val savedRecipes: List<RecipeCard> = emptyList(),
        val shoppingListItems: List<RecipeShoppingUI> = emptyList(),
        val preferredCuisines: List<Cuisine> = emptyList(),
        val favoriteIngredients: List<Ingredient> = emptyList(),
        val dietaryNeeds: List<DietaryNeed> = emptyList(),
        val cookingRole: CookingRole = CookingRole(),
        val followingList: List<String> = emptyList(),
        //val isFollowed: Boolean = false,
        val isValid: Boolean = false
)
