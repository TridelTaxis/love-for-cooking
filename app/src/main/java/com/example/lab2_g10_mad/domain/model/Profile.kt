package com.example.lab2_g10_mad.domain.model

data class Profile (
    val id: String = "",
    val imageURL: String = "",
    val cookingRole: CookingRole = CookingRole(),
    val name: String = "",
    val surname: String = "",
    val tag: String = "",
    val description: String = "",
    val followersCount: Int = 0,
    val recipesCount: Int = 0,
    val preferredCuisineIds: List<String> = emptyList(),
    val preferredIngredientIds: List<String> = emptyList(),
    val preferredDietaryNeedIds: List<String> = emptyList(),
    val postedRecipeIds: List<String> = emptyList(),
    val doneRecipeIds: List<String> = emptyList(),
    val savedRecipeIds: List<String> = emptyList(),
    val followingList: List<String> = emptyList(),
    //val isFollowed: Boolean = false,
    val shoppingListItems: List<RecipeShopping> = emptyList(),
    val isValid: Boolean = false
)
