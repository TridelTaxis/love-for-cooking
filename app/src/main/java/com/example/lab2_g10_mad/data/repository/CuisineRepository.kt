package com.example.lab2_g10_mad.data.repository

import com.example.lab2_g10_mad.data.db.entity.CuisineEntity
import com.example.lab2_g10_mad.data.interfaces.GenericDataSource
import com.example.lab2_g10_mad.data.mapper.toDomain
import com.example.lab2_g10_mad.domain.interfaces.CuisineRepository
import com.example.lab2_g10_mad.domain.model.Cuisine
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import com.google.firebase.firestore.toObject

class CuisineRepository(private val dataSource: GenericDataSource<CuisineEntity>) : CuisineRepository {

    val LOGTAG = "CuisineRepository"

    override fun getAllCuisines(): Flow<List<Cuisine>> {
        return dataSource.getAll().map { snapshots ->
            snapshots.mapNotNull {documentSnapshot ->
                val entity = documentSnapshot?.toObject<CuisineEntity>()
                entity?.toDomain()
            }
        }
    }

    override fun getCuisineById(id: String): Flow<Cuisine?> {
        return dataSource.getById(id).map { snapshotDocument ->
            val entity = snapshotDocument?.toObject<CuisineEntity>()

            entity?.toDomain()
        }
    }

    override suspend fun getCuisineByIds(idList: List<String>): List<Cuisine> = withContext(Dispatchers.Default){
        val ids = idList.map { id -> id }

        val snapshots = dataSource.getByIds(ids)

        val cuisineList = snapshots.mapNotNull {  documentSnapshot ->
            val entity = documentSnapshot?.toObject<CuisineEntity>()

            entity?.toDomain()
        }

        cuisineList
    }


    override suspend fun deleteCuisineById(id: String): OperationResult<Boolean> =
        withContext(Dispatchers.IO) {
        return@withContext OperationResult.Success(true) // TODO delete cuisine
    }

    override suspend fun updateCuisine(updatedCuisine: Cuisine): OperationResult<Cuisine?> =
        withContext(Dispatchers.IO) {
        return@withContext OperationResult.Success(updatedCuisine) // TODO update cuisine
    }

    override suspend fun mockupData(data: List<CuisineEntity>): OperationResult<List<Cuisine>> =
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
