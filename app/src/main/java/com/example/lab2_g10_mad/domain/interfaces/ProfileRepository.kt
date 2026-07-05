package com.example.lab2_g10_mad.domain.interfaces

import com.example.lab2_g10_mad.data.db.entity.ProfileEntity
import com.example.lab2_g10_mad.domain.model.Profile
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.domain.model.RecipeShopping
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

interface ProfileRepository {
     suspend fun getProfileById(id: String?): Profile?
     suspend fun deleteProfileById(id: String?): Boolean

     suspend fun addDoneRecipeId(userId: String?, recipeId: String): OperationResult<Boolean>
     suspend fun addPostedRecipeId(userId: String?, recipeId: String): OperationResult<Boolean>
     suspend fun removePostedRecipeId(userId: String?, recipeId: String): OperationResult<Boolean>
     suspend fun saveNewRecipeId(profileId: String?, recipeId: String): OperationResult<Boolean>

     suspend fun getAllProfilesIds(): List<String>

     suspend fun addNewProfile(newProfile: Profile): Profile?



     suspend fun unsaveRecipe(profileId: String?, recipeId: String): OperationResult<Boolean>
     suspend fun getFavouritesIngredients(profileId: String?): List<String>?
     suspend fun getFavouritesCuisines(profileId: String?): List<String>?
     suspend fun updateProfile(updatedProfile: ProfileEntity): OperationResult<ProfileEntity?>
     suspend fun mockupData(data: List<ProfileEntity>): OperationResult<List<Profile?>>
     suspend fun clearAll(): OperationResult<Boolean>

     // Shopping List operations
     suspend fun addRecipeToShoppingList(profileId: String?, recipe: Recipe): OperationResult<Boolean>
     suspend fun removeShoppingListRecipe(profileId: String?, recipeId: String): OperationResult<Boolean>
     suspend fun updateShoppingListSelectedIngredients(profileId: String?, updatedRecipeList: List<RecipeShopping>): OperationResult<Boolean>

     suspend fun uploadProfileImage(localUriString: String, userId: String): OperationResult<String>
     suspend fun pushProfileIdToFollowingList(loggedUserId: String, profileId: String): OperationResult<Boolean>
     suspend fun removeProfileIdFromFollowingList(loggedUserId: String, profileId: String): OperationResult<Boolean>
     suspend fun changeFollowerCount(profileId: String, change: Int): OperationResult<Boolean>
}