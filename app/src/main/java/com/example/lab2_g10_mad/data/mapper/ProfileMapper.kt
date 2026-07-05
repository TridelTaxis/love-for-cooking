package com.example.lab2_g10_mad.data.mapper

import com.example.lab2_g10_mad.data.db.entity.ProfileEntity
import com.example.lab2_g10_mad.domain.model.Cuisine
import com.example.lab2_g10_mad.domain.model.DietaryNeed
import com.example.lab2_g10_mad.domain.model.Ingredient
import com.example.lab2_g10_mad.domain.model.Profile
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.domain.model.RecipeShopping
import com.example.lab2_g10_mad.ui.model.ProfileUI
import com.example.lab2_g10_mad.ui.model.RecipeShoppingUI

fun ProfileEntity.toDomain(): Profile {
    return Profile(
        id = this.id,
        imageURL = this.imageURL,
        cookingRole = this.cookingRole.toDomain(),
        name = this.name,
        surname = this.surname,
        tag = this.tag,
        description = this.description,
        followersCount = this.followersCount,
        recipesCount = this.recipesCount,
        preferredCuisineIds = this.preferredCuisineIds,
        preferredIngredientIds = this.preferredIngredientIds,
        preferredDietaryNeedIds = this.preferredDietaryNeedIds,
        postedRecipeIds = this.postedRecipeIds,
        doneRecipeIds = this.doneRecipeIds,
        savedRecipeIds = this.savedRecipeIds,
        shoppingListItems = this.shoppingListItems.map { it.toDomain() },
        followingList = this.followingList,
        //isFollowed = this.isFollowed,
        isValid = this.isValid
    )
}
fun Profile.toUIModel(
    saved: List<Recipe?>,
    posted: List<Recipe?>,
    done: List<Recipe?>,
    cuisines: List<Cuisine?>,
    ingredients: List<Ingredient?>,
    dietaryNeeds: List<DietaryNeed?>
): ProfileUI {
    return ProfileUI(
        id = this.id,
        fullName = "${this.name} ${this.surname}",
        tag = this.tag,
        description = this.description,
        profileImageURL = this.imageURL,
        followersNumber = this.followersCount,
        recipesNumber = this.recipesCount,
        cookingRole = this.cookingRole,
        followingList = this.followingList,
        //isFollowed = this.isFollowed,
        isValid = this.isValid,

        postedRecipes = posted.mapNotNull { recipe -> recipe?.toRecipeCard()},
        doneRecipes = done.mapNotNull {recipe -> recipe?.toRecipeCard()},
        savedRecipes = saved.mapNotNull { recipe -> recipe?.toRecipeCard() },
        shoppingListItems = this.shoppingListItems.map { it.toUI() },
        preferredCuisines = cuisines.mapNotNull { cuisine -> cuisine },
        favoriteIngredients = ingredients.mapNotNull { ingredient -> ingredient },
        dietaryNeeds = dietaryNeeds.mapNotNull { dietaryNeeds -> dietaryNeeds }
    )
}

fun Profile.toEntity(): ProfileEntity{
    return ProfileEntity(
        id = this.id,
        name = this.name,
        surname = this.surname,
        tag = this.tag,
        description = this.description,
        imageURL = this.imageURL,
        followersCount = this.followersCount,
        recipesCount = this.recipesCount,
        cookingRole = this.cookingRole.toEntity(),
        followingList = this.followingList,
        //isFollowed = this.isFollowed,
        isValid = this.isValid,

        postedRecipeIds = this.postedRecipeIds,
        doneRecipeIds = this.doneRecipeIds,
        savedRecipeIds = this.savedRecipeIds,
        shoppingListItems = this.shoppingListItems.map { it.toEntity() },
        preferredCuisineIds = this.preferredCuisineIds,
        preferredIngredientIds = this.preferredIngredientIds,
        preferredDietaryNeedIds = this.preferredDietaryNeedIds
    )
}



