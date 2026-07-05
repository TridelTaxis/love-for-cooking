package com.example.lab2_g10_mad.data.repository

import com.example.lab2_g10_mad.data.db.entity.CookingRoleEntity
import com.example.lab2_g10_mad.data.interfaces.GenericDataSource
import com.example.lab2_g10_mad.data.mapper.toDomain
import com.example.lab2_g10_mad.domain.interfaces.CookingRoleRepository
import com.example.lab2_g10_mad.domain.model.CookingRole
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import com.google.firebase.firestore.toObject

class CookingRoleRepository(
    private val dataSource: GenericDataSource<CookingRoleEntity>
): CookingRoleRepository {
    override fun getAllCookingRoles(): Flow<List<CookingRole>> {
       return dataSource.getAll().map { snapshots ->
           snapshots.mapNotNull { documentSnapshot ->
               val entity = documentSnapshot?.toObject<CookingRoleEntity>()

               entity?.toDomain()
           }
       }
    }

    override fun getCookingRoleById(id: String): Flow<CookingRole?> {
       return dataSource.getById(id).map{ documentSnapshot ->
           val entity = documentSnapshot?.toObject<CookingRoleEntity>()

           entity?.toDomain()
       }
    }

    override suspend fun mockupData(data: List<CookingRoleEntity>): OperationResult<List<CookingRole>> {
        return when (val result = dataSource.mockupData(data)) {
            is OperationResult.Success -> {
                val domainList = result.data.map { it.toDomain() }
                OperationResult.Success(domainList)
            }
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }

    override suspend fun clearAll(): OperationResult<Boolean> {
        return dataSource.clearAll()
    }
}