package com.example.lab2_g10_mad.domain.interfaces

import com.example.lab2_g10_mad.data.db.entity.IngredientEntity
import com.example.lab2_g10_mad.domain.model.Ingredient
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.flow.Flow

interface IngredientRepository {
    fun getAllIngredients(): Flow<List<Ingredient?>>

    fun getIngredientById(id: String): Flow<Ingredient?>

    suspend fun getIngredientByIds(idList: List<String>): List<Ingredient>
    suspend fun updateIngredient(updatedIngredient: Ingredient): OperationResult<Ingredient?>
    suspend fun deleteIngredientById(id: String): OperationResult<Boolean>

    suspend fun mockupData(data: List<IngredientEntity>): OperationResult<List<Ingredient?>>

    suspend fun clearAll(): OperationResult<Boolean>
}