package com.example.lab2_g10_mad.ui.model

data class RecipeShoppingUI(
    val recipeId: String = "",
    val recipeName: String = "",
    val imageURL: String = "",
    val ingredients: List<IngredientUI> = emptyList(),
    val isExpanded: Boolean = false,
    val checkedIngredients: Map<String, Boolean> = emptyMap()
)
