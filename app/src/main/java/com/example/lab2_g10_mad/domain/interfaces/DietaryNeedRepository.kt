package com.example.lab2_g10_mad.domain.interfaces

import com.example.lab2_g10_mad.data.db.entity.DietaryNeedEntity
import com.example.lab2_g10_mad.domain.model.DietaryNeed
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.flow.Flow

interface DietaryNeedRepository {
    fun getAllDietaryNeeds(): Flow<List<DietaryNeed>>

    fun getDietaryNeedById(id: String): Flow<DietaryNeed?>

    suspend fun getDietaryNeedByIds(idList: List<String>): List<DietaryNeed>

    suspend fun updateDietaryNeed(updatedDietaryNeed: DietaryNeed): OperationResult<DietaryNeed?>

    suspend fun deleteDietaryNeedId(id: String): OperationResult<Boolean>

    suspend fun mockupData(data: List<DietaryNeedEntity>): OperationResult<List<DietaryNeed?>>

    suspend fun clearAll(): OperationResult<Boolean>
}