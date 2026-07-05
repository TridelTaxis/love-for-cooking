package com.example.lab2_g10_mad.domain.model

data class IngredientWithQuantity(
    val ingredient: Ingredient = Ingredient(),
    val quantity: Int = -1,
)
