package com.example.lab2_g10_mad.data.db.entity

import com.example.lab2_g10_mad.data.db.util.Entity
import com.google.firebase.firestore.PropertyName

data class ProfileEntity(
    override val id: String = "",
    val imageURL: String = "",
    val cookingRole: CookingRoleEntity = CookingRoleEntity(),
    val name: String = "",
    val surname: String = "",
    val tag: String = "",
    val description: String = "",
    val followersCount: Int = 0,
    val recipesCount: Int = 0,
    val preferredCuisineIds: List<String> = emptyList(),
    val preferredIngredientIds: List<String> = emptyList(),
    val preferredDietaryNeedIds: List<String> = emptyList(),
    val postedRecipeIds: List<String> = emptyList(),
    val doneRecipeIds: List<String> = emptyList(),
    val savedRecipeIds: List<String> = emptyList(),
    val shoppingListItems: List<RecipeShoppingEntity> = emptyList(),
    val followingList: List<String> = emptyList(),
    //val isFollowed: Boolean = false,

    @get:PropertyName("isValid")
    @set:PropertyName("isValid")
    var isValid: Boolean = false
): Entity