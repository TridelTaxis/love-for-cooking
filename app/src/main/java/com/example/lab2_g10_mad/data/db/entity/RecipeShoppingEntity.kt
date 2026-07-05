package com.example.lab2_g10_mad.data.db.entity

import com.example.lab2_g10_mad.domain.model.IngredientWithQuantity

data class RecipeShoppingEntity(
    val recipeId: String = "",
    val recipeName: String = "",
    val imageURL: String = "",
    val ingredients: List<IngredientWithQuantity> = emptyList()
)
