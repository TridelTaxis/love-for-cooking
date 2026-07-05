package com.example.lab2_g10_mad.data.repository

import android.util.Log
import com.example.lab2_g10_mad.data.db.entity.IngredientEntity
import com.example.lab2_g10_mad.data.interfaces.GenericDataSource
import com.example.lab2_g10_mad.data.mapper.toDomain
import com.example.lab2_g10_mad.domain.interfaces.IngredientRepository
import com.example.lab2_g10_mad.domain.model.Ingredient
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import com.google.firebase.firestore.toObject
import kotlinx.coroutines.flow.flowOf

class IngredientRepository(private val dataSource: GenericDataSource<IngredientEntity>) : IngredientRepository {
//    override fun getAllIngredients(): Flow<List<Ingredient>> {
//       return dataSource.getAll()
//           .map { snapshots ->
//               snapshots.mapNotNull { documentSnapshot ->
//                   val entity = documentSnapshot?.toObject<IngredientEntity>()
//
//                   entity?.toDomain()
//               }
//           }
//
//    }

    override fun getAllIngredients(): Flow<List<Ingredient>> {
        return dataSource.getAll()
            .map { snapshots ->
                snapshots.mapNotNull { documentSnapshot ->
                    try {
                        val entity = documentSnapshot?.toObject<IngredientEntity>()
                        entity?.toDomain()
                    } catch (e: Exception) {
                        Log.w("IngredientRepository", "Skip wrong document: ${documentSnapshot?.id}", e)
                        null
                    }
                }
            }
    }

    override fun getIngredientById(id: String): Flow<Ingredient?> {
       return dataSource.getById(id)
           .map { documentSnapshot ->
               val entity  =  documentSnapshot?.toObject<IngredientEntity>()
               entity?.toDomain()
            }
    }

    override suspend fun getIngredientByIds(idList: List<String>): List<Ingredient> = withContext(Dispatchers.Default) {
        val ids = idList.map { id -> id }

        val snapshots = dataSource.getByIds(ids)

        val ingredientList = snapshots.mapNotNull {  documentSnapshot ->
            val entity = documentSnapshot?.toObject<IngredientEntity>()

            entity?.toDomain()
        }

        ingredientList
    }


    override suspend fun updateIngredient(updatedIngredient: Ingredient): OperationResult<Ingredient?> =
        withContext(Dispatchers.IO) {
        return@withContext OperationResult.Success(updatedIngredient)
    }

    override suspend fun deleteIngredientById(id: String): OperationResult<Boolean> =
        withContext(Dispatchers.IO) {
        return@withContext OperationResult.Success(true) // TODO delete ingredient
    }

    override suspend fun mockupData(data: List<IngredientEntity>): OperationResult<List<Ingredient?>> =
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

}
