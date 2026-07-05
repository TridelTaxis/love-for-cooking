package com.example.lab2_g10_mad.domain.model

data class UpdateProfileRequest(
    val id: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val tag: String = "",
    val description: String = "",
    val imageURL: String = "",
    val cookingRole: CookingRole = CookingRole(),
    val preferredCuisineIds: List<String> = emptyList(),
    val preferredIngredientIds: List<String> = emptyList(),
    val preferredDietaryNeedIds: List<String> = emptyList(),
    val postedRecipeIds: List<String> = emptyList()
)