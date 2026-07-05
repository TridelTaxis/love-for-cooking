package com.example.lab2_g10_mad.ui.model

data class SearchParamsUI(
    val query: String = "",
    val selectedCuisineNames: List<String> = emptyList(),
    val selectedDietNames: List<String> = emptyList(),
    val selectedIngredientNames: List<String> = emptyList(),
    val costRange: Int? = null,
    val difficulty: Int? = null,
    val maxCalories: Int = 700,
    val courseId: Int? = null,
    val profileId: String = "",
    val delivered: Boolean? = null
)

fun SearchParamsUI.isEmpty(): Boolean {
    return query.isEmpty() &&
            selectedCuisineNames.isEmpty() &&
            selectedDietNames.isEmpty() &&
            selectedIngredientNames.isEmpty() &&
            costRange == null &&
            difficulty == null &&
            courseId == null &&
            profileId == "" &&
            delivered == null
}