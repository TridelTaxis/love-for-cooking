package com.example.lab2_g10_mad.ui.model

import com.example.lab2_g10_mad.domain.model.CookingStep

data class RecipeUI(
    val id: String = "",
    val title: String = "",
    val ownerId: String? = "",
    val authorName: String = "",
    val authorImageUrl: String = "",
    val courseType: String = "",
    val dietaryNeeds: List<String> = emptyList(),
    val imageRes: Int = -1,
    val imageURL: String = "",
    val stats: RecipeStatsData = RecipeStatsData(),
    val cuisineList: List<CuisineUI> = emptyList(),
    val ingredientUIS: List<IngredientUI> = emptyList(),
    val instructions: List<CookingStep> = emptyList(),
    val reviewUIS: List<ReviewUI> = emptyList(),
    val rating: Float = -1F,
    val reviewCount: Int = -1,
    val chefsSecret: String? = null
)