package com.example.lab2_g10_mad.data.mapper

import com.example.lab2_g10_mad.data.db.entity.RecipeEntity
import com.example.lab2_g10_mad.data.db.entity.RecipeShoppingEntity
import com.example.lab2_g10_mad.domain.model.CookingStep
import com.example.lab2_g10_mad.domain.model.CostRange
import com.example.lab2_g10_mad.domain.model.CourseType
import com.example.lab2_g10_mad.domain.model.Difficulty
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.domain.model.RecipeShopping
import com.example.lab2_g10_mad.domain.model.Review
import com.example.lab2_g10_mad.ui.model.CostRangeUI
import com.example.lab2_g10_mad.ui.model.CourseTypeUI
import com.example.lab2_g10_mad.ui.model.DifficultyUI
import com.example.lab2_g10_mad.ui.model.IngredientUI
import com.example.lab2_g10_mad.ui.model.RecipeCard
import com.example.lab2_g10_mad.ui.model.RecipeShoppingUI
import com.example.lab2_g10_mad.ui.model.RecipeUI
import com.example.lab2_g10_mad.ui.model.ReviewUI

// Entity to Domain
fun RecipeEntity.toDomain(): Recipe {
    return Recipe(
        id = this.id,
        dietaryNeeds = if (this.dietaryNeeds.isNotEmpty()) {
            this.dietaryNeeds.map { it.toDomain() }
        } else if (this.dietaryNeed.id.isNotBlank()) {
            listOf(this.dietaryNeed.toDomain())
        } else {
            emptyList()
        },
        imageURL = this.imageURL,
        name = this.name,
        recipeOwner = this.recipeOwner,
        rating = this.rating,
        reviewCount = this.reviewCount,
        reviewList = this.reviewList,
        prepTime = this.prepTime,
        servingCount = this.servingCount,
        costRange = CostRange.fromInt(this.costRange),
        difficulty = Difficulty.fromInt(this.difficulty),
        courseType = CourseType.fromInt(this.courseType),
        cuisineList = this.cuisineList.map{ it.toDomain() },
        ingredientList = this.ingredientList,
        instructionList = this.instructionList,
        chefSecret = this.chefSecret,
        savedCount = this.savedCount,
    )
}

// Domain to Entity
fun Recipe.toEntity(): RecipeEntity{
    return RecipeEntity(
        id = this.id,
        dietaryNeeds = this.dietaryNeeds.map { it.toEntity() },
        imageURL = this.imageURL,
        name = this.name,
        recipeOwner = this.recipeOwner,
        rating = this.rating,
        reviewCount = this.reviewCount,
        reviewList = this.reviewList,
        prepTime = this.prepTime,
        servingCount = this.servingCount,
        costRange = this.costRange.value,
        difficulty = this.difficulty.value,
        courseType = this.courseType.value,
        cuisineList = this.cuisineList.map{ it.toEntity() },
        ingredientList = this.ingredientList,
        instructionList = this.instructionList,
        chefSecret = this.chefSecret,
        savedCount = this.savedCount
    )
}

// Domain to UI card
fun Recipe.toRecipeCard(): RecipeCard {
    return RecipeCard(
        id = this.id,
        recipeName = this.name,
        subTitle = "", //TODO idk what a subtitle is
        rating = this.rating,
        difficulty = when(this.difficulty) {
            Difficulty.EASY -> DifficultyUI.EASY
            Difficulty.MEDIUM -> DifficultyUI.MEDIUM
            Difficulty.HARD -> DifficultyUI.HARD
        },
        prepTime = this.prepTime,
        imageURL = this.imageURL,
        isSaved = false,
        courseType = when (this.courseType) {
            CourseType.APPETIZER   -> "Appetizer"
            CourseType.MAIN_COURSE -> "Main Course"
            CourseType.SIDE        -> "Side Dish"
            CourseType.DESSERT     -> "Dessert"
        },
        dietaryNeeds = this.dietaryNeeds.map { it.name },
        reviewCount = this.reviewList.size
    )
}

// Domain to UI
fun Recipe.toUI(): RecipeUI {
    return RecipeUI(
        ownerId = this.recipeOwner.id,
        title = this.name,
        authorName = this.recipeOwner.name,
        authorImageUrl = this.recipeOwner.imageURL,
        imageRes = 0,
        imageURL = this.imageURL,
        stats = com.example.lab2_g10_mad.ui.model.RecipeStatsData(
            prepTime = "${this.prepTime} mins",
            servings = this.servingCount.toString(),
            difficulty = when (this.difficulty) {
                Difficulty.EASY   -> "Easy"
                Difficulty.MEDIUM -> "Intermediate"
                Difficulty.HARD   -> "Advanced"
            },
            cost = when (this.costRange) {
                CostRange.LOW    -> "0-5€"
                CostRange.MEDIUM -> "5-10€"
                CostRange.HIGH   -> "+10€"
            }
        ),
        cuisineList = this.cuisineList.map { it.toUIModel() },
        ingredientUIS = this.ingredientList.map { iwq ->
            IngredientUI(
                id = iwq.ingredient.id,
                name = iwq.ingredient.name,
                imageURL = iwq.ingredient.imageURL,
                unitMeasure = iwq.ingredient.unitMeasure,
                quantity = iwq.quantity
            )
        },
        instructions = this.instructionList.mapIndexed { index, step ->
            CookingStep(
                description = step.description,
                imageURL = step.imageURL
            )
        },
        reviewUIS = this.reviewList.map { review -> review.toUI() },
        rating = this.rating,
        reviewCount = this.reviewCount,
        courseType = when (this.courseType) {
            CourseType.APPETIZER   -> "Appetizer"
            CourseType.MAIN_COURSE -> "Main Course"
            CourseType.SIDE        -> "Side Dish"
            CourseType.DESSERT     -> "Dessert"
        },
        dietaryNeeds = this.dietaryNeeds.map { it.name },
        chefsSecret = this.chefSecret.ifBlank { null }
    )
}

fun Difficulty.toUI(): DifficultyUI = DifficultyUI.fromInt(this.value)
fun DifficultyUI.toDomain(): Difficulty = Difficulty.fromInt(this.value)

fun CourseType.toUI(): CourseTypeUI = CourseTypeUI.fromInt(this.value)
fun CourseTypeUI.toDomain(): CourseType = CourseType.fromInt(this.value)

fun CostRange.toUI(): CostRangeUI = CostRangeUI.fromInt(this.value)
fun CostRangeUI.toDomain(): CostRange = CostRange.fromInt(this.value)

fun Review.toUI(): ReviewUI = ReviewUI(
    id = this.id,
    authorName = this.reviewerName,
    authorTag = this.cookingRole,
    authorImageUrl = this.reviewerImageURL,
    description = this.description,
    score = this.rating,
    photoList = this.photoListURL
)
fun ReviewUI.toDomain(): Review = Review(
    id = this.id,
    reviewerName = this.authorName,
    reviewerImageURL = this.authorImageUrl,
    cookingRole = this.authorTag,
    description = this.description,
    photoListURL = this.photoList,
    rating = this.score
)

// RecipeShopping Mappers
fun Recipe.toRecipeShopping(): RecipeShopping = RecipeShopping(
    recipeId = this.id,
    recipeName = this.name,
    imageURL = this.imageURL,
    ingredients = this.ingredientList
)

fun RecipeShopping.toEntity(): RecipeShoppingEntity = RecipeShoppingEntity(
    recipeId = this.recipeId,
    recipeName = this.recipeName,
    imageURL = this.imageURL,
    ingredients = this.ingredients
)

fun RecipeShoppingEntity.toDomain(): RecipeShopping = RecipeShopping(
    recipeId = this.recipeId,
    recipeName = this.recipeName,
    imageURL = this.imageURL,
    ingredients = this.ingredients
)

fun RecipeShopping.toUI(): RecipeShoppingUI = RecipeShoppingUI(
    recipeId = this.recipeId,
    recipeName = this.recipeName,
    imageURL = this.imageURL,
    ingredients = this.ingredients.map { iwq ->
        IngredientUI(
            id = iwq.ingredient.id,
            name = iwq.ingredient.name,
            imageURL = iwq.ingredient.imageURL,
            unitMeasure = iwq.ingredient.unitMeasure,
            quantity = iwq.quantity
        )
    }
)

fun RecipeShoppingUI.toDomain(): RecipeShopping = RecipeShopping(
    recipeId = this.recipeId,
    recipeName = this.recipeName,
    imageURL = this.imageURL,
    ingredients = this.ingredients.map { ingredientUI ->
        com.example.lab2_g10_mad.domain.model.IngredientWithQuantity(
            ingredient = com.example.lab2_g10_mad.domain.model.Ingredient(
                id = ingredientUI.id,
                name = ingredientUI.name,
                imageURL = ingredientUI.imageURL,
                unitMeasure = ingredientUI.unitMeasure
            ),
            quantity = ingredientUI.quantity
        )
    }
)