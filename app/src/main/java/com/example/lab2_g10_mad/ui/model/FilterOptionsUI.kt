package com.example.lab2_g10_mad.ui.model

data class FilterOptionsUI(
    val availableCuisines: List<CuisineUI>,
    val availableIngredients: List<IngredientUI>,
    val availableDiets: List<DietaryNeedUI>,
)