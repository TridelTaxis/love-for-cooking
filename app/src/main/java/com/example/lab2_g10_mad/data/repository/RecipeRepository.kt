package com.example.lab2_g10_mad.data.repository

import android.util.Log
import com.example.lab2_g10_mad.data.db.entity.RecipeEntity
import com.example.lab2_g10_mad.data.interfaces.GenericDataSource
import com.example.lab2_g10_mad.data.mapper.toDomain
import com.example.lab2_g10_mad.data.mapper.toEntity
import com.example.lab2_g10_mad.domain.interfaces.RecipeRepository
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.domain.util.OperationResult
import com.example.lab2_g10_mad.ui.model.SearchParamsUI
import com.example.lab2_g10_mad.ui.model.isEmpty
import com.google.firebase.firestore.toObject
import kotlin.collections.map
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import com.example.lab2_g10_mad.data.db.FirestorageDataSource

class RecipeRepository(
    private val dataSource: GenericDataSource<RecipeEntity>,
    private val recipesStorage: FirestorageDataSource,
    private val stepsStorage: FirestorageDataSource,
    private val reviewsStorage: FirestorageDataSource
) : RecipeRepository {

    private val LogTag = "RecipeRepository"

//    override fun getAllRecipes(): Flow<List<Recipe>> {
//        return dataSource.getAll().map { snapshot ->
//            snapshot.mapNotNull { snapshotDocument ->
//                val entity = snapshotDocument?.toObject<RecipeEntity>()
//
//                entity?.toDomain()
//            }
//        }
//    }

    override fun getAllRecipes(): Flow<List<Recipe>> {
        return dataSource.getAll().map { snapshot ->
            snapshot.mapNotNull { snapshotDocument ->
                try {
                    val entity = snapshotDocument?.toObject<RecipeEntity>()
                    entity?.toDomain()
                } catch (e: Exception) {
                    Log.w("RecipeRepository", "Skip wrong document: ${snapshotDocument?.id}", e)
                    null
                }
            }
        }
    }

    override suspend fun getNewRecipeId(): String {
        return when(val result = dataSource.getNewDocumentId()){
            is OperationResult.Success -> result.data
            is OperationResult.Error -> ""
        }

    }

    override fun getRecipeById(id: String): Flow<Recipe?> {
        return dataSource.getById(id).map { documentSnapshot ->
            val entity = documentSnapshot?.toObject<RecipeEntity>()

            entity?.toDomain()
        }
    }

    override fun getRecipesByQuery(params: SearchParamsUI): Flow<List<Recipe>> {
        if(params.isEmpty()){
            Log.d(LogTag, "Search parameters are empty. Redirecting to getAll() behavior.")
            return dataSource.getAll().map { documentSnapshots ->
                documentSnapshots.mapNotNull { document ->
                    val entity = document?.toObject<RecipeEntity>()

                    entity?.toDomain()
                }
            }
        }

        Log.d(LogTag, "getRecipesByQuery initiated with params: $params")

        return dataSource.getByQuery(params).map { snapshotList ->
            Log.d(LogTag, "--- New Update From Firestore ---")
            Log.d(LogTag, "Raw documents received from Firestore: ${snapshotList.size}")

            val entities =
                    snapshotList.mapNotNull { snapshotDocument ->
                        snapshotDocument?.toObject<RecipeEntity>()
                    }

            Log.d(LogTag, "Documents successfully converted to RecipeEntity: ${entities.size}")

            val filteredList =
                    entities.filter { entity ->
                        Log.v(LogTag, "Analyzing recipe ID: ${entity.id} - Name: '${entity.name}'")

                        if (params.query.isNotEmpty() &&
                                        !entity.name.lowercase().contains(params.query.lowercase())
                        ) {
                            Log.v(
                                    LogTag,
                                    "  [REJECTED] -> Name does not contain text query '${params.query}'"
                            )
                            return@filter false
                        }

                        if (params.selectedCuisineNames.isNotEmpty()) {
                            val entityCuisineNames = if (entity.cuisineList.isNotEmpty()) {
                                entity.cuisineList.map { it.name }
                            } else {
                                emptyList()
                            }
                            if (!entityCuisineNames.containsAny(params.selectedCuisineNames)) {
                                Log.v(
                                    LogTag,
                                    "  [REJECTED] -> Cuisines '${entity.cuisineList}' do not match any selected filters: ${params.selectedCuisineNames}"
                                )
                                return@filter false
                            }
                        }

                        if (params.selectedDietNames.isNotEmpty()) {
                            val entityDietaryNeeds = if (entity.dietaryNeeds.isNotEmpty()) {
                                entity.dietaryNeeds.map { it.name }
                            } else if (entity.dietaryNeed.name.isNotBlank()) {
                                listOf(entity.dietaryNeed.name)
                            } else {
                                emptyList()
                            }

                            if (!entityDietaryNeeds.containsAny(params.selectedDietNames)) {
                                Log.v(
                                    LogTag,
                                    "  [REJECTED] -> Recipe dietary needs $entityDietaryNeeds do not match any selected filters: ${params.selectedDietNames}"
                                )
                                return@filter false
                            }
                        }

                        if (params.selectedIngredientNames.isNotEmpty()) {
                            val entityIngredientNames = entity.ingredientList.map { it.ingredient.name }

                            if (!entityIngredientNames.containsAny(params.selectedIngredientNames)
                            ) {
                                Log.v(
                                        LogTag,
                                        "  [REJECTED] -> Recipe ingredients $entityIngredientNames do not match any selected filters: ${params.selectedIngredientNames}"
                                )
                                return@filter false
                            }
                        }

                        Log.v(LogTag, "  [ACCEPTED] -> Recipe passed all local Kotlin filters!")
                        true
                    }

            Log.d(LogTag, "Recipes remaining after Kotlin filtering: ${filteredList.size}")

            val domainList = filteredList.map { filteredEntity -> filteredEntity.toDomain() }

            Log.d(
                    LogTag,
                    "Dispatched ${domainList.size} domain converted elements to UseCase/ViewModel."
            )
            Log.d(LogTag, "-----------------------------------------")

            domainList
        }
    }

    private fun <T> List<T>.containsAny(other: List<T>): Boolean = this.any { other.contains(it) }

    override suspend fun getRecipeByIds(idList: List<String>): List<Recipe> =
            withContext(Dispatchers.Default) {
                val ids = idList.map { id -> id }

                val snapshots = dataSource.getByIds(ids)

                val recipeList =
                        snapshots.mapNotNull { documentSnapshot ->
                            val entity = documentSnapshot?.toObject<RecipeEntity>()

                            entity?.toDomain()
                        }

                recipeList
            }

    override suspend fun getRecipeByIdSnapshot(id: String): Recipe {
        val snapshot = dataSource.getSnapById(id) ?: return Recipe()

        return try {
            snapshot.toObject<RecipeEntity>()?.toDomain() ?: Recipe()
        } catch (e: Exception) {
            Log.e(LogTag, "Error parsing RecipeEntity for ID $id: ${e.message}", e)
            Recipe()
        }
    }

    override suspend fun deleteRecipeById(id: String): OperationResult<Boolean> =
            withContext(Dispatchers.IO) {
                dataSource.delete(id)
            }

    override suspend fun updateRecipe(updatedRecipe: Recipe): OperationResult<Recipe?> = withContext(Dispatchers.IO) {
                val entity = updatedRecipe.toEntity()
                return@withContext when (val result = dataSource.update(updatedRecipe.id, entity)) {
                    is OperationResult.Success -> OperationResult.Success(result.data?.toDomain())
                    is OperationResult.Error -> OperationResult.Error(result.message)
                }
            }

    override suspend fun mockupData(data: List<RecipeEntity>): OperationResult<List<Recipe>> =
            withContext(Dispatchers.IO) {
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

    override suspend fun uploadRecipeImage(localUri: String, recipeId: String): OperationResult<String> =
        withContext(Dispatchers.IO) {
            if (localUri.isBlank() || localUri.startsWith("http://") || localUri.startsWith("https://")) {
                return@withContext OperationResult.Success(localUri)
            }
            val filename = "${recipeId}.jpg"
            recipesStorage.uploadFile(localUri, filename)
        }

    override suspend fun uploadStepImages(localUris: List<String>, recipeId: String): OperationResult<List<String>> =
        withContext(Dispatchers.IO) {
            val uploadedUrls = mutableListOf<String>()
            localUris.forEachIndexed { index, uri ->
                if (uri.isBlank() || uri.startsWith("http://") || uri.startsWith("https://")) {
                    uploadedUrls.add(uri)
                } else {
                    val filename = "${recipeId}_step_${index}.jpg"
                    when (val uploadResult = stepsStorage.uploadFile(uri, filename)) {
                        is OperationResult.Success -> uploadedUrls.add(uploadResult.data)
                        is OperationResult.Error -> {
                            return@withContext OperationResult.Error("Failed to upload step $index: ${uploadResult.message}")
                        }
                    }
                }
            }
            OperationResult.Success(uploadedUrls)
        }

    override suspend fun uploadReviewImages(
        localUris: List<String>,
        recipeId: String,
        reviewId: String
    ): OperationResult<List<String>> = withContext(Dispatchers.IO) {
        try {
            val deferreds = localUris.mapIndexed { index, uri ->
                async {
                    if (uri.isBlank() || uri.startsWith("http://") || uri.startsWith("https://")) {
                        OperationResult.Success(uri)
                    } else {
                        val filename = "${recipeId}_${reviewId}_$index.jpg"
                        reviewsStorage.uploadFile(uri, filename)
                    }
                }
            }
            val results = deferreds.awaitAll()
            val uploadedUrls = mutableListOf<String>()
            for (result in results) {
                when (result) {
                    is OperationResult.Success -> uploadedUrls.add(result.data)
                    is OperationResult.Error -> return@withContext OperationResult.Error(result.message)
                }
            }
            OperationResult.Success(uploadedUrls)
        } catch (e: Exception) {
            OperationResult.Error(e.message ?: "Failed to upload review images")
        }
    }
}
