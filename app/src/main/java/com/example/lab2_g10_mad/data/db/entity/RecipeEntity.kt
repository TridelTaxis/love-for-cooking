package com.example.lab2_g10_mad.data.db.entity

import com.example.lab2_g10_mad.data.db.util.Entity
import com.example.lab2_g10_mad.domain.model.CookingStep
import com.example.lab2_g10_mad.domain.model.IngredientWithQuantity
import com.example.lab2_g10_mad.domain.model.RecipeOwner
import com.example.lab2_g10_mad.domain.model.Review

data class RecipeEntity(
    override val id: String = "",
    val imageURL: String = "",
    val name: String = "",
    val recipeOwner: RecipeOwner = RecipeOwner(),
    val rating: Float = -1f,
    val reviewCount: Int = -1,
    val reviewList: List<Review> = emptyList(),
    val prepTime: Int = -1,
    val servingCount: Int = -1,
    val costRange: Int = -1,
    val difficulty: Int = -1,
    val courseType: Int = -1,
    val cuisineList: List<CuisineEntity> = emptyList(),
    val dietaryNeed: DietaryNeedEntity = DietaryNeedEntity(),
    val dietaryNeeds: List<DietaryNeedEntity> = emptyList(),
    val ingredientList: List<IngredientWithQuantity> = emptyList(),
    val instructionList: List<CookingStep> = emptyList(),
    val chefSecret: String = "",
    val savedCount: Int = 0
): Entity