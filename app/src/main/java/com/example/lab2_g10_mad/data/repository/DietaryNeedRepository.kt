package com.example.lab2_g10_mad.data.repository

import com.example.lab2_g10_mad.data.db.entity.DietaryNeedEntity
import com.example.lab2_g10_mad.data.interfaces.GenericDataSource
import com.example.lab2_g10_mad.data.mapper.toDomain
import com.example.lab2_g10_mad.domain.interfaces.DietaryNeedRepository
import com.example.lab2_g10_mad.domain.model.DietaryNeed
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import com.google.firebase.firestore.toObject

class DietaryNeedRepository(private val dataSource: GenericDataSource<DietaryNeedEntity>) : DietaryNeedRepository {

    override fun getAllDietaryNeeds(): Flow<List<DietaryNeed>> {
        return dataSource.getAll().map { snapshots ->
            snapshots.mapNotNull { snapshotDocument ->
                val entity = snapshotDocument?.toObject<DietaryNeedEntity>()

                entity?.toDomain()
            }
        }
    }

    override fun getDietaryNeedById(id: String): Flow<DietaryNeed?> {
        return dataSource.getById(id).map { documentSnapshot ->
            val entity = documentSnapshot?.toObject<DietaryNeedEntity>()

            entity?.toDomain()
        }
    }

    override suspend fun getDietaryNeedByIds(idList: List<String>): List<DietaryNeed> = withContext(Dispatchers.Default) {
        val ids = idList.map { id -> id }

        val snapshots = dataSource.getByIds(ids)

        val dietaryNeeds = snapshots.mapNotNull{ snapshots ->
            val entity = snapshots?.toObject<DietaryNeedEntity>()

            entity?.toDomain()
        }

        dietaryNeeds
    }


    override suspend fun updateDietaryNeed(updatedDietaryNeed: DietaryNeed): OperationResult<DietaryNeed?> =
        withContext(Dispatchers.IO) {
        return@withContext OperationResult.Success(updatedDietaryNeed)
    }

    override suspend fun deleteDietaryNeedId(id: String): OperationResult<Boolean> =
        withContext(Dispatchers.IO) {
        return@withContext OperationResult.Success(true) // TODO delete ingredient
    }

    override suspend fun mockupData(data: List<DietaryNeedEntity>): OperationResult<List<DietaryNeed>> =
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