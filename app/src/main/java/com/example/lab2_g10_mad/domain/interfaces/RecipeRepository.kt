package com.example.lab2_g10_mad.domain.interfaces

import com.example.lab2_g10_mad.data.db.entity.RecipeEntity
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.domain.util.OperationResult
import com.example.lab2_g10_mad.ui.model.SearchParamsUI
import kotlinx.coroutines.flow.Flow

interface RecipeRepository {

     fun getAllRecipes(): Flow<List<Recipe>>

     fun getRecipeById(id: String): Flow<Recipe?>

     fun getRecipesByQuery(params: SearchParamsUI): Flow<List<Recipe>>

     suspend fun getNewRecipeId(): String

     suspend fun getRecipeByIds(idList: List<String>): List<Recipe>

     suspend fun getRecipeByIdSnapshot(id: String): Recipe

     suspend fun deleteRecipeById(id: String): OperationResult<Boolean>

     suspend fun updateRecipe(updatedRecipe: Recipe): OperationResult<Recipe?>

     suspend fun mockupData(data: List<RecipeEntity>): OperationResult<List<Recipe>>

     suspend fun clearAll(): OperationResult<Boolean>

     suspend fun uploadRecipeImage(localUri: String, recipeId: String): OperationResult<String>

     suspend fun uploadStepImages(localUris: List<String>, recipeId: String): OperationResult<List<String>>

     suspend fun uploadReviewImages(localUris: List<String>, recipeId: String, reviewId: String): OperationResult<List<String>>
}
