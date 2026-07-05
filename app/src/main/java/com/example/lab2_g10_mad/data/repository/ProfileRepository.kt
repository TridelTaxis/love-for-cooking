package com.example.lab2_g10_mad.data.repository


import android.util.Log
import com.example.lab2_g10_mad.data.db.entity.ProfileEntity
import com.example.lab2_g10_mad.data.interfaces.GenericDataSource
import com.example.lab2_g10_mad.data.mapper.toDomain
import com.example.lab2_g10_mad.data.mapper.toRecipeShopping
import com.example.lab2_g10_mad.data.mapper.toEntity
import com.example.lab2_g10_mad.domain.interfaces.ProfileRepository
import com.example.lab2_g10_mad.domain.model.Profile
import com.example.lab2_g10_mad.domain.model.Recipe

import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.Dispatchers

import kotlinx.coroutines.withContext
import com.google.firebase.firestore.toObject
import kotlinx.coroutines.flow.first

import com.example.lab2_g10_mad.data.db.FirestorageDataSource
import com.example.lab2_g10_mad.domain.model.RecipeShopping

class ProfileRepository(
    private val dataSource: GenericDataSource<ProfileEntity>,
    private val storageSource: FirestorageDataSource
): ProfileRepository {

    val TAG = "ProfileRepository"

    override suspend fun getAllProfilesIds(): List<String> {
        return dataSource.getAllSnap().mapNotNull { documentSnapshot ->
            val entity = documentSnapshot.toObject<ProfileEntity>()

            if (entity != null) {
                documentSnapshot.id
            } else {
                null
            }
        }
    }

    /**
     * We don't need a reactive Flow for the profile snapshot.
     * The profile screen is essentially read-only; its state cannot change
     * while the user is actively viewing it. Since profile modifications
     * happen on separate pages, a standard one-shot fetch is sufficient.
     */
    override suspend fun getProfileById(id: String?): Profile? {
        if (id == null) return null
        val documentEntity = dataSource.getById(id).first()

        val entity = documentEntity?.toObject<ProfileEntity>()
        return entity?.toDomain()
    }

    override suspend fun unsaveRecipe(profileId: String?, recipeId: String): OperationResult<Boolean> =
        withContext(Dispatchers.IO) {
            if (profileId == null) {
                return@withContext OperationResult.Error("Profile ID cannot be null")
            }
            val profileSnapshot = dataSource.getById(profileId).first()
                ?: return@withContext OperationResult.Error("Profile not found")

            val profileEntity = profileSnapshot.toObject<ProfileEntity>() ?:
            return@withContext OperationResult.Error("Profile entity null")


            val updatedProfile = profileEntity.copy(
                savedRecipeIds = profileEntity.savedRecipeIds - recipeId
            )

            return@withContext when (val result = dataSource.update(profileId, updatedProfile)) {
                is OperationResult.Success -> OperationResult.Success(true)
                is OperationResult.Error -> OperationResult.Error(result.message)
            }
        }

    override suspend fun getFavouritesIngredients(profileId: String?): List<String>? {
        return dataSource.getById(profileId ?: return null).first()
            ?.toObject<ProfileEntity>()
            ?.preferredIngredientIds
    }

    override suspend fun getFavouritesCuisines(profileId: String?): List<String>? {
        return dataSource.getById(profileId ?: return null).first()
            ?.toObject<ProfileEntity>()
            ?.preferredCuisineIds
    }


    override suspend fun saveNewRecipeId(
        profileId: String?,
        recipeId: String
    ): OperationResult<Boolean> = withContext(Dispatchers.IO) {
        if (profileId == null) {
            return@withContext OperationResult.Error("Profile ID cannot be null")
        }
        val profileSnapshot = dataSource.getById(profileId).first()
            ?: return@withContext OperationResult.Error("Profile not found")

        val profileEntity = profileSnapshot.toObject<ProfileEntity>() ?:
        return@withContext OperationResult.Error("Profile entity null")

        if (recipeId in profileEntity.savedRecipeIds) {
            return@withContext OperationResult.Success(true)
        }

        //add  recipe to saved recipes and update profile
        val updatedProfile = profileEntity.copy(
            savedRecipeIds = profileEntity.savedRecipeIds + recipeId
        )

        //save the updated pofile
        return@withContext when (val result = dataSource.update(profileId, updatedProfile)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }


    }

    override suspend fun addDoneRecipeId(
        userId: String?,
        recipeId: String
    ): OperationResult<Boolean> = withContext(Dispatchers.IO) {
        if (userId == null) {
            return@withContext OperationResult.Error("Profile ID cannot be null")
        }
        val profileSnapshot = dataSource.getById(userId).first()
            ?: return@withContext OperationResult.Error("Profile not found")


        val profileEntity = profileSnapshot.toObject<ProfileEntity>() ?:
            return@withContext OperationResult.Error("Profile entity null")


        if (profileEntity.doneRecipeIds.contains(recipeId)) {
            return@withContext OperationResult.Error("Recipe already in done list")
        }

        val updatedProfile = profileEntity.copy(doneRecipeIds = profileEntity.doneRecipeIds + recipeId)
        return@withContext when (val result = dataSource.update(userId, updatedProfile)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }

    override suspend fun addPostedRecipeId(
        userId: String?,
        recipeId: String
    ): OperationResult<Boolean> = withContext(Dispatchers.IO) {
        if (userId == null) {
            return@withContext OperationResult.Error("Profile ID cannot be null")
        }
        val profileSnapshot = dataSource.getById(userId).first()
            ?: return@withContext OperationResult.Error("Profile not found")

        val profileEntity = profileSnapshot.toObject<ProfileEntity>() ?:
        return@withContext OperationResult.Error("Profile entity null")

        // Check if recipe is already in posted recipes, if so, nothing to do return success
        if (profileEntity.postedRecipeIds.contains(recipeId)) {
            return@withContext OperationResult.Success(true)
        }

        val updatedProfile = profileEntity.copy(
            postedRecipeIds = profileEntity.postedRecipeIds + recipeId,
            recipesCount = profileEntity.recipesCount + 1
        )
        return@withContext when (val result = dataSource.update(userId, updatedProfile)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }

    override suspend fun removePostedRecipeId(
        userId: String?,
        recipeId: String
    ): OperationResult<Boolean> = withContext(Dispatchers.IO) {
        if (userId == null) {
            return@withContext OperationResult.Error("Profile ID cannot be null")
        }
        val profileSnapshot = dataSource.getById(userId).first()
            ?: return@withContext OperationResult.Error("Profile not found")

        val profileEntity = profileSnapshot.toObject<ProfileEntity>() ?:
        return@withContext OperationResult.Error("Profile entity null")

        // If not in list, nothing to remove
        if (!profileEntity.postedRecipeIds.contains(recipeId)) {
            return@withContext OperationResult.Success(true)
        }

        val updatedProfile = profileEntity.copy(
            postedRecipeIds = profileEntity.postedRecipeIds.filter { it != recipeId },
            recipesCount = (profileEntity.recipesCount - 1).coerceAtLeast(0)
        )
        return@withContext when (val result = dataSource.update(userId, updatedProfile)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }

    override suspend fun addRecipeToShoppingList(
        profileId: String?,
        recipe: Recipe
    ): OperationResult<Boolean> = withContext(Dispatchers.IO) {
        if (profileId == null) {
            return@withContext OperationResult.Error("Profile ID cannot be null")
        }
        val profileSnapshot = dataSource.getById(profileId).first()
            ?: return@withContext OperationResult.Error("Profile not found")

        val profileEntity = profileSnapshot.toObject<ProfileEntity>() ?:
        return@withContext OperationResult.Error("Profile entity null")

        // Check if recipe is already in shopping list
        if (profileEntity.shoppingListItems.any { it.recipeId == recipe.id }) {
            return@withContext OperationResult.Success(true)
        }

        // Convert recipe to RecipeShopping and add to list
        val recipeShopping = recipe.toRecipeShopping()
        val updatedProfile = profileEntity.copy(
            shoppingListItems = profileEntity.shoppingListItems + recipeShopping.toEntity()
        )

        return@withContext when (val result = dataSource.update(profileId, updatedProfile)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }

    override suspend fun removeShoppingListRecipe(
        profileId: String?,
        recipeId: String
    ): OperationResult<Boolean> = withContext(Dispatchers.IO) {
        if (profileId == null) {
            return@withContext OperationResult.Error("Profile ID cannot be null")
        }
        val profileSnapshot = dataSource.getById(profileId).first()
            ?: return@withContext OperationResult.Error("Profile not found")

        val profileEntity = profileSnapshot.toObject<ProfileEntity>() ?:
        return@withContext OperationResult.Error("Profile entity null")

        val updatedProfile = profileEntity.copy(
            shoppingListItems = profileEntity.shoppingListItems.filter { it.recipeId != recipeId }
        )

        return@withContext when (val result = dataSource.update(profileId, updatedProfile)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }

    override suspend fun updateShoppingListSelectedIngredients(
        profileId: String?,
        updatedRecipeList: List<RecipeShopping>
    ): OperationResult<Boolean> = withContext(Dispatchers.IO) {
        if (profileId == null) {
            return@withContext OperationResult.Error("Profile ID cannot be null")
        }
        val profileSnapshot = dataSource.getById(profileId).first()
            ?: return@withContext OperationResult.Error("Profile not found")

        val profileEntity = profileSnapshot.toObject<ProfileEntity>() ?:
        return@withContext OperationResult.Error("Profile entity null")

        // Convert RecipeShopping to RecipeShoppingEntity
        val updatedShoppingListItems = updatedRecipeList.map { recipeShopping -> recipeShopping.toEntity() }

        val updatedProfile = profileEntity.copy(
            shoppingListItems = updatedShoppingListItems
        )

        return@withContext when (val result = dataSource.update(profileId, updatedProfile)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }

    override suspend fun addNewProfile(newProfile: Profile): Profile? {
        return newProfile
    }

    override suspend fun deleteProfileById(id: String?): Boolean = withContext(Dispatchers.IO) {
        true
    }

    override suspend fun updateProfile(updatedProfile: ProfileEntity): OperationResult<ProfileEntity?> {
        val localUri = updatedProfile.imageURL
        val profileId = updatedProfile.id

        val finalImageUrl = if (localUri.startsWith("content://") || localUri.startsWith("file://")) {
            Log.d(TAG, "Local URI detected. Starting upload to Firebase Storage...")

            when (val uploadResult = uploadProfileImage(localUriString = localUri, userId = profileId)) {
                is OperationResult.Success -> {
                    Log.i(TAG, "Image uploaded successfully. Remote URL: ${uploadResult.data}")
                    uploadResult.data
                }
                is OperationResult.Error -> {
                    Log.e(TAG, "Image upload failed: ${uploadResult.message}")
                    return OperationResult.Error("Failed to update profile: image upload failed due to: ${uploadResult.message}")
                }
            }
        } else {
            localUri
        }
        val profileToSave = updatedProfile.copy(imageURL = finalImageUrl)

        Log.d(TAG, "Updating profile document in Firestore for ID: $profileId")
        return dataSource.update(profileId, profileToSave)
    }

    override suspend fun mockupData(data: List<ProfileEntity>): OperationResult<List<Profile>> =
        withContext(Dispatchers.IO){
            return@withContext when (val result = dataSource.mockupData(data)) {
                is OperationResult.Success -> {
                    val domainList = result.data.map { it.toDomain() }
                    OperationResult.Success(domainList)
                }

                is OperationResult.Error -> OperationResult.Error(result.message)
            }
        }

    override suspend fun clearAll(): OperationResult<Boolean> =
        withContext(Dispatchers.IO) {
        return@withContext dataSource.clearAll()
    }

    /**
     * Upload a new foto for the user id, the new photo will be named as his profile id
     * in profile_pictures folder
     *
     * "profile_picture" folder naming can be found in AppModule
     */
    override suspend fun uploadProfileImage(
        localUriString: String,
        userId: String
    ): OperationResult<String> = withContext(Dispatchers.IO) {
        storageSource.uploadFile(localUriString, userId)
    }

    override suspend fun pushProfileIdToFollowingList(
        loggedUserId: String,
        profileId: String
    ): OperationResult<Boolean> = withContext(Dispatchers.IO) {
        val currentProfileSnapshot = dataSource.getById(loggedUserId).first()
            ?: return@withContext OperationResult.Error("Profile not found")
        val currentProfileEntity = currentProfileSnapshot.toObject<ProfileEntity>() ?:
        return@withContext OperationResult.Error("Profile entity null")
        val updatedCurrentProfile = currentProfileEntity.copy(
            followingList = currentProfileEntity.followingList + profileId
        )
        Log.d(TAG, "Updating profile document in Firestore for ID: $loggedUserId")
        return@withContext when (val result = dataSource.update(loggedUserId, updatedCurrentProfile)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }

    override suspend fun removeProfileIdFromFollowingList(
        loggedUserId: String,
        profileId: String
    ): OperationResult<Boolean> = withContext(Dispatchers.IO) {
        val currentProfileSnapshot = dataSource.getById(loggedUserId).first()
            ?: return@withContext OperationResult.Error("Profile not found")
        val currentProfileEntity = currentProfileSnapshot.toObject<ProfileEntity>() ?:
        return@withContext OperationResult.Error("Profile entity null")
        val updatedCurrentProfile = currentProfileEntity.copy(
            followingList = currentProfileEntity.followingList - profileId
        )
        Log.d(TAG, "Updating profile document in Firestore for ID: $loggedUserId")
        return@withContext when (val result = dataSource.update(loggedUserId, updatedCurrentProfile)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }

    override suspend fun changeFollowerCount(
        profileId: String, change: Int
    ): OperationResult<Boolean> = withContext(Dispatchers.IO){
        val profileSnapshot = dataSource.getById(profileId).first()
            ?: return@withContext OperationResult.Error("Profile not found")

        val profileEntity = profileSnapshot.toObject<ProfileEntity>() ?:
        return@withContext OperationResult.Error("Profile entity null")

        val updatedProfile = profileEntity.copy(
            followersCount = profileEntity.followersCount + change
        )
        Log.d(TAG, "Updating profile document in Firestore for ID: $profileId")
        return@withContext when (val result = dataSource.update(profileId, updatedProfile)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }
}