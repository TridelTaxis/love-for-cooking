package com.example.lab2_g10_mad.domain.model

data class RecipeShopping(
    val recipeId: String = "",
    val recipeName: String = "",
    val imageURL: String = "",
    val ingredients: List<IngredientWithQuantity> = emptyList()
)
