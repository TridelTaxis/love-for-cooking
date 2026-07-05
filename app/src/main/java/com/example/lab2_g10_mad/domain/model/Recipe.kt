package com.example.lab2_g10_mad.domain.model


data class Recipe (
    val id: String = "",
    val imageURL: String = "",
    val name: String = "",
    val cuisineList: List<Cuisine> = emptyList(),
    val dietaryNeeds: List<DietaryNeed> = emptyList(),
    val recipeOwner: RecipeOwner = RecipeOwner(),
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val prepTime: Int = -1,
    val servingCount: Int = -1,
    val costRange: CostRange = CostRange.LOW,
    val difficulty: Difficulty = Difficulty.HARD,
    val courseType: CourseType = CourseType.MAIN_COURSE,
    val ingredientList: List<IngredientWithQuantity> = emptyList(),
    val instructionList: List<CookingStep> = emptyList(),
    val chefSecret: String = "",
    val reviewList: List<Review> = emptyList(),
    val savedCount: Int = 0
)





