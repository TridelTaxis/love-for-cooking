package com.example.lab2_g10_mad.domain.interfaces

import com.example.lab2_g10_mad.data.db.entity.CuisineEntity
import com.example.lab2_g10_mad.domain.model.Cuisine
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.flow.Flow

interface CuisineRepository {

        fun getAllCuisines(): Flow<List<Cuisine>>

        fun getCuisineById(id: String): Flow<Cuisine?>

        suspend fun getCuisineByIds(idList: List<String>): List<Cuisine>

        suspend fun deleteCuisineById(id: String): OperationResult<Boolean>

        suspend fun updateCuisine(updatedCuisine: Cuisine): OperationResult<Cuisine?>

        suspend fun mockupData(data: List<CuisineEntity>): OperationResult<List<Cuisine>>
        suspend fun clearAll(): OperationResult<Boolean>
}